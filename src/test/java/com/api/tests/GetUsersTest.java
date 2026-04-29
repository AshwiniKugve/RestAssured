package com.api.tests;

import com.api.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

public class GetUsersTest extends BaseTest {

    @Test
    public void getUsers() {

        Response response =
                given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("size()",greaterThan(0))
                .extract()
                .response();

        System.out.println(response.asPrettyString());
    }
}