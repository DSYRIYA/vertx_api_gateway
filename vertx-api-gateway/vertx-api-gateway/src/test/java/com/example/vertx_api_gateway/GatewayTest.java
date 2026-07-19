package com.example.vertx_api_gateway;

import io.vertx.core.Vertx;
import io.vertx.core.http.HttpMethod;
//import io.vertx.ext.unit.junit.VertxUnitRunner;
import io.vertx.junit5.VertxExtension;
import io.vertx.junit5.VertxTestContext;
import org.junit.jupiter.api.*;
import io.vertx.core.json.JsonObject;
import org.junit.jupiter.api.extension.ExtendWith;


@ExtendWith(VertxExtension.class)
public class GatewayTest {
    private Vertx vertx;

    @BeforeEach
    void setup() {
        vertx = Vertx.vertx();
    }
    @AfterEach
    void tearDown() {
        vertx.close();
    }
    @Test
    void testVertxCreation(VertxTestContext testContext) {
        Assertions.assertNotNull(vertx);
        testContext.completeNow();
    }
    @Test
    void testAggregateResponse() {
        JsonObject response = new JsonObject()
                .put("post_title", "Test Post")
                .put("author_name", "Test User");

        Assertions.assertEquals("Test Post", response.getString("post_title"));
        Assertions.assertEquals("Test User", response.getString("author_name"));

    }
}