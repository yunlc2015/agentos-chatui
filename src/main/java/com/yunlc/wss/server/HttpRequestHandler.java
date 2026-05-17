package com.yunlc.wss.server;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.*;
import io.netty.handler.codec.http.*;
import io.netty.handler.codec.http.cors.CorsHandler;
import io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory;
import io.netty.util.AttributeKey;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.util.ObjectUtils;

import static io.netty.handler.codec.http.HttpHeaderNames.*;
import static io.netty.handler.codec.http.HttpMethod.GET;
import static io.netty.handler.codec.http.HttpResponseStatus.*;
import static io.netty.handler.codec.http.HttpVersion.HTTP_1_1;

/**
 * @Description: Process request information
 */
public class HttpRequestHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    private static final InternalLogger log = InternalLoggerFactory.getInstance(HttpRequestHandler.class);

    private final WebSocketEndpointRouter endpointRouter;
    //private final WebSocketConfig webSocketConfig;
    private final EventExecutorGroup eventExecutorGroup;
    private final boolean isCors;

    public HttpRequestHandler(WebSocketEndpointRouter endpointRouter, WebSocketConfig webSocketConfig, EventExecutorGroup eventExecutorGroup, boolean isCors) {
        this.endpointRouter = endpointRouter;
        //this.webSocketConfig = webSocketConfig;
        this.eventExecutorGroup = eventExecutorGroup;
        this.isCors = isCors;
    }

    /**
     * Receive message
     *
     * @param ctx ChannelHandlerContext
     * @param msg FullHttpRequest
     */
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest msg) throws Exception {
        try {
            handleHttpRequest(ctx, msg);
        } catch (TypeMismatchException e) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, BAD_REQUEST);
            sendHttpResponse(ctx, msg, res);
            log.error(e);
        } catch (Exception e) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, INTERNAL_SERVER_ERROR);
            sendHttpResponse(ctx, msg, res);
            log.error(e);
        }
    }

    /**
     * Processing error
     *
     * @param ctx   ChannelHandlerContext
     * @param cause Throwable
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        endpointRouter.doOnError(ctx.channel(), cause);
    }

    /**
     * Close inactive connections
     *
     * @param ctx ChannelHandlerContext
     */
    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        endpointRouter.doOnClose(ctx.channel());
        super.channelInactive(ctx);
    }

    /**
     * Handle messages
     *
     * @param ctx ChannelHandlerContext
     * @param req FullHttpRequest
     */
    private void handleHttpRequest(ChannelHandlerContext ctx, FullHttpRequest req) {
        // Handle a bad request.
        if (!req.decoderResult().isSuccess()) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, BAD_REQUEST);
            sendHttpResponse(ctx, req, res);
            return;
        }

        // Allow only GET methods.
        if (req.method() != GET) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN);
            sendHttpResponse(ctx, req, res);
            return;
        }

        HttpHeaders headers = req.headers();
        String host = headers.get(HttpHeaderNames.HOST);
        if (ObjectUtils.isEmpty(host)) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN);
            sendHttpResponse(ctx, req, res);
            return;
        }

        // if (!ObjectUtils.isEmpty(webSocketEndpointServer.getHost()) && !webSocketEndpointServer.getHost().equals("0.0.0.0") && !webSocketEndpointServer.getHost().equals(host.split(":")[0])) {
        //     if (forbiddenByteBuf != null) {
        //         res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN, forbiddenByteBuf.retainedDuplicate());
        //     } else {
        //         res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN);
        //     }
        //     sendHttpResponse(ctx, req, res);
        //     return;
        // }

        QueryStringDecoder decoder = new QueryStringDecoder(req.uri());
        String path = decoder.path();
        if ("/favicon.ico".equals(path)) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, NOT_FOUND);
            sendHttpResponse(ctx, req, res);
            return;
        }

        Channel channel = ctx.channel();

        //path match
        String pattern = endpointRouter.match(path);
        // Set<WsPathMatcher> pathMatcherSet = webSocketEndpointServer.getPathMatcherSet();
        // for (WsPathMatcher pathMatcher : pathMatcherSet) {
        //     if (pathMatcher.matchAndExtract(decoder, channel)) {
        //         pattern = pathMatcher.getPattern();
        //         break;
        //     }
        // }

        if (pattern == null) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, NOT_FOUND);
            sendHttpResponse(ctx, req, res);
            return;
        }

        if (!req.headers().contains(UPGRADE) || !req.headers().contains(SEC_WEBSOCKET_KEY) || !req.headers().contains(SEC_WEBSOCKET_VERSION)) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN);
            sendHttpResponse(ctx, req, res);
            return;
        }

        String subprotocols = null;

        if (!endpointRouter.doBeforeHandshake(channel, pattern, decoder.parameters())) {
        //if (!channel.isActive()) {
            FullHttpResponse res = new DefaultFullHttpResponse(HTTP_1_1, FORBIDDEN);
            sendHttpResponse(ctx, req, res);
            return;
        }

        AttributeKey<String> subprotocolsAttrKey = AttributeKey.valueOf("subprotocols");
        if (channel.hasAttr(subprotocolsAttrKey)) {
            subprotocols = ctx.channel().attr(subprotocolsAttrKey).get();
        }

        // Handshake
        WebSocketServerHandshakerFactory wsFactory = new WebSocketServerHandshakerFactory(getWebSocketLocation(req), subprotocols, true); //, webSocketConfig.getMaxFramePayloadLength());
        WebSocketServerHandshaker webSocketServerHandshaker = wsFactory.newHandshaker(req);
        if (webSocketServerHandshaker == null) {
            WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(channel);
        } else {
            ChannelPipeline pipeline = ctx.pipeline();
            pipeline.remove(ctx.name());
            // if (webSocketConfig.getReaderIdleTimeSeconds() != 0 || webSocketConfig.getWriterIdleTimeSeconds() != 0 || webSocketConfig.getAllIdleTimeSeconds() != 0) {
            //     pipeline.addLast(new IdleStateHandler(webSocketConfig.getReaderIdleTimeSeconds(), webSocketConfig.getWriterIdleTimeSeconds(), webSocketConfig.getAllIdleTimeSeconds()));
            // }
            // if (webSocketConfig.isUseCompressionHandler()) {
            //     pipeline.addLast(new WebSocketServerCompressionHandler());
            // }
            pipeline.addLast(new WebSocketFrameAggregator(Integer.MAX_VALUE));
            // if (webSocketConfig.isUseEventExecutorGroup()) {
            //     pipeline.addLast(eventExecutorGroup, new WebSocketFrameHandler(endpointRouter));
            // } else {
                pipeline.addLast(new WebSocketFrameHandler(endpointRouter));
            // }
            String finalPattern = pattern;
            webSocketServerHandshaker.handshake(channel, req).addListener(future -> {
                if (future.isSuccess()) {
                    if (isCors) {
                        pipeline.remove(CorsHandler.class);
                    }
                    endpointRouter.doOnOpen(channel, finalPattern, decoder.parameters());
                } else {
                    webSocketServerHandshaker.close(channel, new CloseWebSocketFrame());
                }
            });
        }

    }

    private static void sendHttpResponse(ChannelHandlerContext ctx, FullHttpRequest req, FullHttpResponse res) {
        // Generate an error page if response getStatus code is not OK (200).
        int statusCode = res.status().code();
        if (statusCode != OK.code() && res.content().readableBytes() == 0) {
            ByteBuf buf = Unpooled.copiedBuffer(res.status().toString(), CharsetUtil.UTF_8);
            res.content().writeBytes(buf);
            buf.release();
        }
        HttpUtil.setContentLength(res, res.content().readableBytes());

        // Send the response and close the connection if necessary.
        ChannelFuture f = ctx.channel().writeAndFlush(res);
        if (!HttpUtil.isKeepAlive(req) || statusCode != OK.code()) {
            f.addListener(ChannelFutureListener.CLOSE);
        }
    }

    private static String getWebSocketLocation(FullHttpRequest req) {
        String location = req.headers().get(HttpHeaderNames.HOST) + req.uri();
        return "ws://" + location;
    }
}
