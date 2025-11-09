package com.playercontroller.api.client;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RestClient {

    private final RequestSpecification spec;

    public RestClient(String baseUrl) {
        RestAssured.baseURI = baseUrl;

        this.spec = new RequestSpecBuilder()
              .setContentType(ContentType.JSON)
              .addFilter(new AllureRestAssured())
              .addFilter(new RequestLoggingFilter())
              .addFilter(new ResponseLoggingFilter())
              .build();
    }

    public RequestSpecification given() {
        return RestAssured.given().spec(spec);
    }
}