package com.api.utils;

import org.testng.Assert;

import io.restassured.response.Response;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int statusCode) {

        Assert.assertEquals(response.getStatusCode(), statusCode);

    }

    public static void validateResponseTime(Response response, long time) {

        Assert.assertTrue(response.getTime() < time);

    }
}