package com.api.login;

import static io.restassured.RestAssured.*;

import java.util.List;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static org.hamcrest.Matchers.*;
public class LoginTest {

	public static void main(String[] args) {
		
		Response response = given()
				
				.when()
				
				.get("https://jsonplaceholder.typicode.com/users")
				
				.then()
				
				.statusCode(200)
				
				.time(lessThan(3000L))
				
				.extract().response();
		
		System.out.print(response.getStatusCode());
		System.out.println(response.getTime());
		System.out.println(response.asString());
		
			}
}