package com.api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginApi3Test {

    @Test(description = "Verify Login API Test is working fine")
    public void LoginTest() {
//        baseURI = "http://64.227.160.186:8080";
        Response response = given().baseUri("http://64.227.160.186:8080").
                header("Content-Type", "application/json").
                body("{\"username\": \"Nirala Raushan\",\n" + "  \"password\": \"Abcd@1234\"}").
                post("/api/auth/login");

        System.out.println("Response code is: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200, "Response code is passed");
    }
}