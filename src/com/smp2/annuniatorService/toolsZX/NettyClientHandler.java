package com.smp2.annuniatorService.toolsZX;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import com.smp.test.LogTestServer;

public class NettyClientHandler extends ChannelInboundHandlerAdapter {
    private final MessageProcessor messageProcessor;

    public NettyClientHandler(MessageProcessor messageProcessor) {
        this.messageProcessor = messageProcessor;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
        try {
            ByteBuf bb = (ByteBuf) msg;
            byte[] data = new byte[bb.readableBytes()];
            bb.readBytes(data);
            
            messageProcessor.processTcpData(data);
        } finally {
            ReferenceCountUtil.release(msg);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        LogTestServer.WriteDebugLog("[NettyClient] Channel exception: " + cause.getMessage());
        ctx.close();
    }
}