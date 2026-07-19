package com.example.vertx_api_gateway.handler;

import com.example.vertx_api_gateway.service.GatewayService;
import io.vertx.core.Vertx;
import io.vertx.ext.web.RoutingContext;

public class GatewayHandler {

    private final GatewayService gatewayService;

    public GatewayHandler(Vertx vertx) {
        this.gatewayService = new GatewayService(vertx);
    }

    public void aggregate(RoutingContext context) {

        gatewayService.getAggregatedData()

                .onSuccess(response -> {

                    context.response()
                            .putHeader("Content-Type", "application/json")
                            .end(response.encode());

                })

                .onFailure(error -> {

                    context.response()
                            .setStatusCode(500)
                            .putHeader("Content-Type", "application/json")
                            .end("{\"error\":\"Failed to fetch data\"}");

                });

    }

}
