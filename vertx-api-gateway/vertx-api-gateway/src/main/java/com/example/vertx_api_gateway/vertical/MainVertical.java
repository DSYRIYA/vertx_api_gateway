package com.example.vertx_api_gateway.vertical;
import io.vertx.core.AbstractVerticle;
import io.vertx.ext.web.Router;
import com.example.vertx_api_gateway.handler.GatewayHandler;

public class MainVertical extends AbstractVerticle {

    @Override
    public void start() {

        Router router = Router.router(vertx);

        router.get("/")
                .handler(context -> {
                    context.response()
                            .putHeader("content-type", "text/plain")
                            .end("Welcome to Vert.x API Gateway");
                });

        GatewayHandler gatewayHandler = new GatewayHandler(vertx);
        router.get("/aggregate")
                .handler(gatewayHandler::aggregate);

        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080, result -> {
                    if (result.succeeded()) {
                        System.out.println("Server started on port 8080");
                    } else {
                        result.cause().printStackTrace();
                    }
                });
    }

}