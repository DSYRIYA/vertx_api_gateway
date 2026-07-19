package com.example.vertx_api_gateway.service;

import io.vertx.core.CompositeFuture;
import io.vertx.core.Future;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.WebClient;

public class GatewayService {

    private final WebClient webClient;

    public GatewayService(Vertx vertx) {
        this.webClient = WebClient.create(vertx);
    }

    public Future<JsonObject> getAggregatedData() {

        Future<JsonObject> postFuture =
                webClient
                        .getAbs("https://jsonplaceholder.typicode.com/posts/1")
                        .send()
                        .map(response -> response.bodyAsJsonObject());

        Future<JsonObject> userFuture =
                webClient
                        .getAbs("https://jsonplaceholder.typicode.com/users/1")
                        .send()
                        .map(response -> response.bodyAsJsonObject());

        return CompositeFuture
                .all(postFuture, userFuture)
                .map(result -> {

                    JsonObject post = result.resultAt(0);
                    JsonObject user = result.resultAt(1);

                    JsonObject response = new JsonObject();

                    response.put("post_title", post.getString("title"));
                    response.put("author_name", user.getString("name"));

                    return response;
                });

    }

}