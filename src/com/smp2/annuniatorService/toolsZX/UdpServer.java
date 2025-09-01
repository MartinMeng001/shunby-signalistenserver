package com.smp2.annuniatorService.toolsZX;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import com.smp.test.LogTestServer;

public class UdpServer {
    private static final int BUFFER_SIZE = 1024 * 1024;
    private final int port;
    private final MessageProcessor messageProcessor;
    private final AtomicBoolean isRunning = new AtomicBoolean(true);
    private Thread serverThread;

    public UdpServer(int port, MessageProcessor messageProcessor) {  // 修改构造函数
        this.port = port;
        this.messageProcessor = messageProcessor;
    }

    public void start() {
        serverThread = new Thread(this::run);
        serverThread.setName("UDP-Server");
        serverThread.start();
    }

    private void run() {
        try {
            DatagramChannel channel = DatagramChannel.open();
            channel.configureBlocking(false);
            DatagramSocket socket = channel.socket();
            
            InetSocketAddress address = new InetSocketAddress(port);
            socket.bind(address);
            
            Selector selector = Selector.open();
            channel.register(selector, SelectionKey.OP_READ);
            
            ByteBuffer readBuffer = ByteBuffer.allocate(BUFFER_SIZE);
            System.out.println("[UdpServer] Started on port " + port);
            
            while (isRunning.get() && !Thread.currentThread().isInterrupted()) {
                if (selector.select() > 0) {
                    Iterator<SelectionKey> selectedKeys = selector.selectedKeys().iterator();
                    while (selectedKeys.hasNext()) {
                        SelectionKey key = selectedKeys.next();
                        selectedKeys.remove();
                        
                        if (key.isReadable()) {
                            DatagramChannel datagramChannel = (DatagramChannel) key.channel();
                            ((Buffer) readBuffer).clear();
                            datagramChannel.receive(readBuffer);
                            ((Buffer) readBuffer).flip();
                            
                            byte[] data = new byte[readBuffer.remaining()];
                            readBuffer.get(data);
                            messageProcessor.processUdpData(data);
                        }
                    }
                }
            }
            
            channel.close();
            selector.close();
            
        } catch (IOException e) {
            LogTestServer.WriteDebugLog("[UdpServer] Error: " + e.getMessage());
        }
    }

    public void shutdown() {
        isRunning.set(false);
        if (serverThread != null) {
            serverThread.interrupt();
            try {
                serverThread.join(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}