package com.example.vertx_api_gateway;
import com.example.vertx_api_gateway.vertical.MainVertical;
import io.vertx.core.Vertx;

public class Main {
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();

        vertx.deployVerticle(new MainVertical(), result -> {

            if (result.succeeded()) {
                System.out.println("MainVerticle deployed successfully!");
            } else {
                System.out.println("Deployment failed!");
                result.cause().printStackTrace();
            }
        });

    }
}
