package com.api.login;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.api.payload.Payload;
import com.api.base.BaseTest;
import com.api.utils.ResponseValidator;

public class PostAPI extends BaseTest{
	
		 @Test
		    public void createUser() {

		        Response response = request
		        		
		        .body(Payload.createUser())

		        .when()

		        .post("/users")

		        .then()

		        .extract().response();

		        ResponseValidator.validateStatusCode(response, 201);
		        
		        System.out.println(response.asString());
		    }
		}