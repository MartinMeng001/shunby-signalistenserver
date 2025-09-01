package com.smp2.annuniatorService.toolsZX;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Timer;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.context.ApplicationContext;
import com.smp.common.MyApplicationContextUtil;
import com.smp.test.LogTestServer;
import com.smp2.collections.StatusSetAllDevices;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import serverInfo.ServerInfo;

public class NettyClientMode {
    // 基础配置参数
    private final String host;
    private final int port;
    private final int reconnectSleepSeconds;
    private final int serverUdpListenPort;
    
    // Channel和连接状态
    private Channel channel;
    private final AtomicBoolean isConnected = new AtomicBoolean(false);
    public Date LastSendTime = new Date();
    public Date LastRecvTime = new Date();
    
    // 线程池和消息处理
    private final MessageProcessor messageProcessor;
    private final UdpServer udpServer;
    private final WebSocketClientStart wsClient;
    
    // 同步对象
    private final Object sendLock = new Object();

    public NettyClientMode(String host, int port, int reconnectSleepSeconds) {
        this.host = host;
        this.port = port;
        this.reconnectSleepSeconds = reconnectSleepSeconds;
        this.serverUdpListenPort = ServerInfo.getAnnuniatorUDPListenPort();
        
        // 初始化消息处理器和UDP服务器
        this.messageProcessor = new MessageProcessor();
        this.udpServer = new UdpServer(serverUdpListenPort, this.messageProcessor);
        
        // 初始化WebSocket客户端
        ApplicationContext context = MyApplicationContextUtil.getContext();
        this.wsClient = (WebSocketClientStart) context.getBean("websocketclient");
    }

    public void Run() {
        // 启动消息处理器
        messageProcessor.start();
        
     // 启动TCP客户端（非阻塞）
        Thread tcpThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    startTcpClient();
                    // 如果startTcpClient正常退出，说明需要重连
                    System.out.println("[NettyClient] Connection lost, reconnecting in " + reconnectSleepSeconds + " seconds");
                    Thread.sleep(reconnectSleepSeconds * 1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    LogTestServer.WriteDebugLog("[NettyClient] Error in TCP client: " + e.getMessage());
                    try {
                        Thread.sleep(reconnectSleepSeconds * 1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }, "TCP-Client-Thread");
        tcpThread.start();
        
        // 启动UDP服务器
        udpServer.start();
    }

    private void startTcpClient() {
        EventLoopGroup group = new NioEventLoopGroup(4);
        try {
            Bootstrap bootstrap = new Bootstrap()
                .group(group)
                .channel(NioSocketChannel.class)
                .option(ChannelOption.TCP_NODELAY, true)
                .option(ChannelOption.SO_KEEPALIVE, true)
                .handler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(SocketChannel ch) {
                        LogTestServer.WriteDebugLog("[NettyClient] Initializing channel...");
                        ch.pipeline().addLast(new NettyClientHandler(messageProcessor));
                    }
                });

            doConnect(bootstrap, group);
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[NettyClient] TCP client error: " + e.getMessage());
            throw e; // 抛出异常以触发重连
        } finally {
            group.shutdownGracefully();
        }
    }

    private void doConnect(Bootstrap bootstrap, EventLoopGroup group) {
        try {
            ChannelFuture future = bootstrap.connect(host, port).sync();
            
            future.addListener((ChannelFutureListener) f -> {
                if (f.isSuccess()) {
                    isConnected.set(true);
                    channel = f.channel();
                    System.out.println("[NettyClient] Connected successfully");
                    
                    // 连接成功后延迟2秒执行登录
                    Timer timer = new Timer();
                    timer.schedule(new LoginTask(wsClient), 2000);
                } else {
                    isConnected.set(false);
                    System.out.println("[NettyClient] Connection failed");
                    // 连接失败，关闭 Channel，触发重连
                    f.channel().close();
                }
            });

            // 等待连接关闭
            future.channel().closeFuture().sync();
        } catch (InterruptedException e) {
            LogTestServer.WriteDebugLog("[NettyClient] Connection interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            isConnected.set(false);
            StatusSetAllDevices.setOfflineAll();
        }
    }
   

    public void Send2Server(String msg) {
        try {
            if (this.channel != null && this.channel.isActive()) {
                synchronized (sendLock) {
                    String formattedMsg = String.format("|+----+|%s|*----*|", msg);
                    byte[] msgBytes = formattedMsg.getBytes(StandardCharsets.UTF_8);
                    
                    // 分片发送大消息
                    int chunkSize = 4096;
                    int length = msgBytes.length;
                    
                    for (int offset = 0; offset < length; offset += chunkSize) {
                        int remaining = Math.min(chunkSize, length - offset);
                        ByteBuf buf = Unpooled.buffer(remaining);
                        buf.writeBytes(msgBytes, offset, remaining);
                        channel.writeAndFlush(buf);
                    }
                    
                    LastSendTime = new Date();
                }
            }
        } catch (Exception ex) {
            LogTestServer.WriteDebugLog("[NettyClient] Send error: " + ex.getMessage());
        }
    }

    public boolean getConnected() {
        if (this.channel == null) return false;
        if (!this.channel.isActive()) {
            if (isConnected.get()) {
                isConnected.set(false);
                this.channel.close();
            }
            return false;
        }
        return true;
    }

    public void shutdown() {
        try {
            // 关闭消息处理器
            messageProcessor.shutdown();
            
            // 关闭UDP服务器
            udpServer.shutdown();
            
            // 关闭channel
            if (channel != null) {
                channel.close().sync();
            }
            
            System.out.println("[NettyClient] Shutdown completed");
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[NettyClient] Shutdown error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}