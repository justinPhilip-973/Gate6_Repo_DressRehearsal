package com.ust.sdet.gate6.shopkart.api;

import com.ust.sdet.gate6.shopkart.api.client.ApiClient;
import com.ust.sdet.gate6.shopkart.config.ApiConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.request;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductSearch extends ApiClient {
    public Response getSearchResults(String keyword){

        return given()
                .spec(request())
                .pathParam("search", keyword)
                .when()
                .get("/products?q=lamp{search}");
    }

//    public boolean response200(Response resp){
//        return assertTrue(200, resp.extract().statusCode())
//    }
}
