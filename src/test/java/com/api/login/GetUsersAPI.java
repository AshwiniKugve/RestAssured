package com.api.login;

import static io.restassured.RestAssured.*;

import java.util.List;

import io.restassured.response.Response;

public class GetUsersAPI {

    public static void main(String[] args) {
        
        Response response = given()
        
        .when()
        
        .get("https://jsonplaceholder.typicode.com/users")
        
        .then()
        
        .extract().response();

        int size = response.path("size()");
        System.out.println(size);
        
        //String name = response.path("[0].name");
        //System.out.println(name);
        
        String address= response.path("[0].address.city");
        System.out.println(address);
        
        List<String> names =response.path("name");
        System.out.println(names);
        
        List<String> addresses = response.path("address");
        System.out.println(addresses);
    }
}