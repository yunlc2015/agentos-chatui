package com.yunlc.wss;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.yunlc.wss.impl.CsEndpointHandler;
import com.yunlc.wss.impl.RobotEndpointHandler;
import com.yunlc.wss.server.WebSocketEndpointRouter;
import com.yunlc.wss.server.WebsocketServer;

@SpringBootApplication
public class WssApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(WssApplication.class,args);
    }

    @Autowired
    private WebsocketServer websocketServer;

    @Autowired
    private WebSocketEndpointRouter endpointRouter;

    @Autowired
    private CsEndpointHandler csEpHandler;

    @Autowired
    private RobotEndpointHandler robotEpHandler;

    /**
     * netty 启动
     * @param args
     * @throws Exception
     */
    @Override
    public void run(String... args) throws Exception {
        endpointRouter.addHandler("/cs", csEpHandler);
        endpointRouter.addHandler("/robot", robotEpHandler);
        websocketServer.start();
    }
}
