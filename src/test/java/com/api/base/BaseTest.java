package com.api.base;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.specification.RequestSpecification;

import org.testng.annotations.BeforeClass;

public class BaseTest {

	 protected RequestSpecification request;
//before
    @BeforeClass
    public void setup() {
        
        RestAssured.baseURI ="https://jsonplaceholder.typicode.com";
        		//"https://jsonplaceholder.typicode.com";
        
        request= given()
        		.header("Content-Type","application/json");
    }
}