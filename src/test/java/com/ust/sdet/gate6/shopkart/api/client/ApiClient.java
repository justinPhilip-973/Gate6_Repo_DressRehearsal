package com.ust.sdet.gate6.shopkart.api.client;

import com.ust.sdet.gate6.shopkart.config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public abstract class ApiClient {
    static {
        RestAssured.baseURI = ApiConfig.baseUrl();
    }
    protected RequestSpecification request() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    protected RequestSpecification authorizedRequest(String token) {
        return request()
                .header("Authorization", "Bearer " + token);
    }
}