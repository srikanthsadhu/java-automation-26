package com.automation.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;

import java.util.HashMap;
import java.util.Map;

public class APIHelper {
    private RequestSpecification request;
    private Response response;
    private Map<String, String> headers;
    private String requestBody;
    private String baseUrl;

    public APIHelper() {
        this.headers = new HashMap<>();
        this.baseUrl = ConfigReader.getApiBaseUrl();
        RestAssured.baseURI = this.baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        RestAssured.baseURI = baseUrl;
    }

    public void setAuthToken(String token) {
        headers.put("Authorization", token);
    }

    public void setHeader(String key, String value) {
        headers.put(key, value);
    }

    public void setRequestBody(String body) {
        this.requestBody = body;
    }

    public Response sendGetRequest(String endpoint) {
        request = SerenityRest.given()
                .headers(headers);
        response = request.get(endpoint);
        return response;
    }

    public Response sendPostRequest(String endpoint) {
        request = SerenityRest.given()
                .headers(headers)
                .body(requestBody);
        response = request.post(endpoint);
        return response;
    }

    public Response sendDeleteRequest(String endpoint) {
        request = SerenityRest.given()
                .headers(headers);
        response = request.delete(endpoint);
        return response;
    }

    public Response sendPutRequest(String endpoint) {
        request = SerenityRest.given()
                .headers(headers)
                .body(requestBody);
        response = request.put(endpoint);
        return response;
    }

    public Response getResponse() {
        return response;
    }

    public int getStatusCode() {
        return response != null ? response.getStatusCode() : 0;
    }

    public String getResponseBody() {
        return response != null ? response.getBody().asString() : "";
    }

    public void clearHeaders() {
        headers.clear();
    }

    public void resetRequest() {
        headers.clear();
        requestBody = null;
        response = null;
    }
}
