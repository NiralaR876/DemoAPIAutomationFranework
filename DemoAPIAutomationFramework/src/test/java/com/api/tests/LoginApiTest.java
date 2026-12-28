package com.api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest {

    @Test(description = "Verify Login API Test is working fine")
    public void LoginTest() {

        RestAssured.baseURI = "http://64.227.160.186:8080";
        RequestSpecification x = RestAssured.given();
        RequestSpecification y = x.header("Content-Type", "application/json");
        RequestSpecification z = y.body("{\"username\": \"Nirala Raushan\",\n" + "  \"password\": \"Abcd@1234\"}");
        Response response = z.post("/api/auth/login");
        System.out.println("Response code is: " + response.asPrettyString());


        Assert.assertEquals(response.getStatusCode(), 200, "Response code is passed");
}
}