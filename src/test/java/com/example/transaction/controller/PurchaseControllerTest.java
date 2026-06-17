package com.example.transaction.controller;

import com.example.transaction.service.PurchaseService;
import com.example.transaction.service.exception.InsufficientFundsException;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

@QuarkusTest
public class PurchaseControllerTest {

    @InjectMock
    PurchaseService purchaseService;

    @Test
    public void testPurchaseProduct_Success() {
        Long customerId = 1L;
        Long productId = 1L;

        given()
                .pathParam("customerId", customerId)
                .pathParam("productId", productId)
                .when()
                .post("/api/purchase/{customerId}/{productId}")
                .then()
                .statusCode(200)
                .body(is("Purchase successful"));

        verify(purchaseService).purchaseProduct(customerId, productId);
    }

    @Test
    public void testPurchaseProduct_InsufficientFunds() {
        Long customerId = 1L;
        Long productId = 1L;

        doThrow(new InsufficientFundsException("Insufficient funds for the purchase"))
                .when(purchaseService).purchaseProduct(customerId, productId);

        given()
                .pathParam("customerId", customerId)
                .pathParam("productId", productId)
                .when()
                .post("/api/purchase/{customerId}/{productId}")
                .then()
                .statusCode(400)
                .body(is("Insufficient funds for the purchase"));

        verify(purchaseService).purchaseProduct(customerId, productId);
    }

    @Test
    public void testPurchaseProduct_InternalServerError() {
        Long customerId = 1L;
        Long productId = 1L;

        doThrow(new RuntimeException("An error occurred"))
                .when(purchaseService).purchaseProduct(customerId, productId);

        given()
                .pathParam("customerId", customerId)
                .pathParam("productId", productId)
                .when()
                .post("/api/purchase/{customerId}/{productId}")
                .then()
                .statusCode(500)
                .body(is("An error occurred"));

        verify(purchaseService).purchaseProduct(customerId, productId);
    }
}
