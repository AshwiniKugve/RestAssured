package com.api.tests;

import com.api.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UpdateUserTest extends BaseTest {

    @Test
    public void updateUser() {

        String requestBody = "{\n" +
                "  \"name\": \"John Updated\",\n" +
                "  \"job\": \"Senior QA\"\n" +
                "}";

        Response response =
                given()
                .header("Content-Type","application/json")
                .body(requestBody)
                .when()
                .put("/users/1")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println(response.asPrettyString());
    }
}