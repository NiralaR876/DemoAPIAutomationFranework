package com.api.base;
import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseService { // Wrapper for Rest Assured

    // BASE URI
    // For creating the request
    // For handling the response

    private static final String BASE_URL = "http://64.227.160.186:8080";
    private RequestSpecification requestSpecification;
    public BaseService() {
        requestSpecification = RestAssured.given().baseUri(BASE_URL);
    }
}
