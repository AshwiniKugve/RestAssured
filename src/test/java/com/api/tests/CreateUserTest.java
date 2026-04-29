package com.api.tests;

import com.api.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUser() {

        /*String requestBody = "{\n" +
                "  \"name\": \"John\",\n" +
                "  \"job\": \"QA Engineer\"\n" +
                "}";*/
    	Map<String, String> requestBody = new HashMap<>();
    	requestBody.put("name", "John");
    	requestBody.put("job", "QA Engineer");

        Response response =
                given()
                .header("Content-Type","application/json")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .extract()
                .response();

        System.out.println(response.asPrettyString());
    }
}

