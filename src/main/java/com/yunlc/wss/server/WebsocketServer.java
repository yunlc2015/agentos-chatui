package com.yunlc.wss.server;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.cors.CorsConfig;
import io.netty.handler.codec.http.cors.CorsConfigBuilder;
import io.netty.handler.codec.http.cors.CorsHandler;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.ssl.SslContext;
import io.netty.util.concurrent.DefaultEventExecutorGroup;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.yunlc.wss.config.AppConfig;

import javax.net.ssl.SSLException;

/**
 */
@Component
public class WebsocketServer {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(WebsocketServer.class);

    @Autowired
    private WebSocketEndpointRouter endpointRouter;

    @Autowired
    private WebSocketConfig websocketConfig;

    @Autowired
    private AppConfig config;

    /**
     * Start Netty
     */
    public void start() throws InterruptedException, SSLException {
        EventExecutorGroup eventExecutorGroup = null;
        final SslContext sslCtx = null;
        // SSL
        // if (!ObjectUtils.isEmpty(webSocketEndpointConfig.getKeyStore())) {
        //     sslCtx = SslUtils.createSslContext(
        //             webSocketEndpointConfig.getKeyPassword(),
        //             webSocketEndpointConfig.getKeyStore(),
        //             webSocketEndpointConfig.getKeyStoreType(),
        //             webSocketEndpointConfig.getKeyStorePassword(),
        //             webSocketEndpointConfig.getTrustStore(),
        //             webSocketEndpointConfig.getTrustStoreType(),
        //             webSocketEndpointConfig.getTrustStorePassword()
        //     );
        // } else {
        //     sslCtx = null;
        // }

        final CorsConfig corsConfig = null; //createCorsConfig(
        //         websocketConfig.getCorsOrigins(),
        //         websocketConfig.getCorsAllowCredentials()
        // );

        if (websocketConfig.isUseEventExecutorGroup()) {
            eventExecutorGroup = new DefaultEventExecutorGroup(websocketConfig.getEventExecutorGroupThreads() == 0 ? 16 : websocketConfig.getEventExecutorGroupThreads());
        }

        EventLoopGroup bossGroup = new NioEventLoopGroup(websocketConfig.getBossLoopGroupThreads());
        EventLoopGroup workerGroup = new NioEventLoopGroup(websocketConfig.getWorkerLoopGroupThreads());

        ServerBootstrap bootstrap = new ServerBootstrap();
        EventExecutorGroup finalEventExecutorGroup = eventExecutorGroup;

        try {
            bootstrap.group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel.class)
                // ConnectTimeoutMillis
                //.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, websocketConfig.getConnectTimeoutMillis())
                // Waiting queue
                // .option(ChannelOption.SO_BACKLOG, websocketConfig.getSoBacklog())
                // .childOption(ChannelOption.WRITE_SPIN_COUNT, websocketConfig.getWriteSpinCount())
                // .childOption(ChannelOption.WRITE_BUFFER_WATER_MARK, new WriteBufferWaterMark(websocketConfig.getWriteBufferLowWaterMark(), websocketConfig.getWriteBufferHighWaterMark()))
                // .childOption(ChannelOption.TCP_NODELAY, websocketConfig.isTcpNodelay())
                // .childOption(ChannelOption.SO_KEEPALIVE, websocketConfig.isSoKeepalive())
                // .childOption(ChannelOption.SO_LINGER, websocketConfig.getSoLinger())
                // .childOption(ChannelOption.ALLOW_HALF_CLOSURE, websocketConfig.isAllowHalfClosure())
                .handler(new LoggingHandler(LogLevel.DEBUG))
                .childHandler(new ChannelInitializer<NioSocketChannel>() {
                    @Override
                    protected void initChannel(NioSocketChannel ch) {
                        ChannelPipeline pipeline = ch.pipeline();
                        // if (sslCtx != null) {
                        //     pipeline.addFirst(sslCtx.newHandler(ch.alloc()));
                        // }

                        // http解码器
                        pipeline.addLast(new HttpServerCodec());
                        // http聚合器
                        pipeline.addLast(new HttpObjectAggregator(65536));

                        // if (corsConfig != null) {
                        //     pipeline.addLast(new CorsHandler(corsConfig));
                        // }

                        pipeline.addLast(
                                new HttpRequestHandler(
                                        endpointRouter,
                                        websocketConfig,
                                        finalEventExecutorGroup,
                                        corsConfig != null
                                )
                        );
                    }
                });

            // if (websocketConfig.getSoRcvbuf() != -1) {
            //     bootstrap.childOption(ChannelOption.SO_RCVBUF, websocketConfig.getSoRcvbuf());
            // }

            // if (websocketConfig.getSoSndbuf() != -1) {
            //     bootstrap.childOption(ChannelOption.SO_SNDBUF, websocketConfig.getSoSndbuf());
            // }

            ChannelFuture future = bootstrap.bind(config.getWssPort())
                .addListener(new ChannelFutureListener() {
                    @Override
                    public void operationComplete(ChannelFuture future) throws Exception {
                        if (future.isSuccess()) {
                            logger.info("WebsocketServer started. port: {}", config.getWssPort());
                        } else {
                            logger.error("WebsocketServer start failed. cause: {}", future.cause().getMessage(), future.cause());
                        }
                    }
                })
                .sync();
            future.channel().closeFuture().sync();

        } finally {
            bossGroup.shutdownGracefully().syncUninterruptibly();
            workerGroup.shutdownGracefully().syncUninterruptibly();
        }
    }

    /**
     * Cross Configuration
     *
     * @param corsOrigins          address
     * @param corsAllowCredentials Whether credentials exist
     * @return CorsConfig
     */
    private CorsConfig createCorsConfig(String[] corsOrigins, Boolean corsAllowCredentials) {
        if (corsOrigins.length == 0) {
            return null;
        }
        CorsConfigBuilder corsConfigBuilder = null;

        for (String corsOrigin : corsOrigins) {
            if ("*".equals(corsOrigin)) {
                // any
                corsConfigBuilder = CorsConfigBuilder.forAnyOrigin();
                break;
            }
        }

        if (corsConfigBuilder == null) {
            corsConfigBuilder = CorsConfigBuilder.forOrigins(corsOrigins);
        }

        // Whether to send cookies
        if (corsAllowCredentials != null && corsAllowCredentials) {
            corsConfigBuilder.allowCredentials();
        }

        corsConfigBuilder.allowNullOrigin();
        return corsConfigBuilder.build();
    }

    /**
     * Access to services
     *
     * @return WebSocketEndpointServer
     */
    public WebSocketEndpointRouter getEndpointRouter() {
        return endpointRouter;
    }
}
