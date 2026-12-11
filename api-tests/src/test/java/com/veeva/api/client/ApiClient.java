package com.veeva.api.client;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    private final RequestSpecification baseSpec;

    public ApiClient(String baseUri) {
        this.baseSpec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    public Response get(String endpoint) {
        return RestAssured.given().spec(baseSpec).when().get(endpoint).then().extract().response();
    }

    public Response postWithBearerAuth(String endpoint, String bearerToken, String jsonBody) {
        return RestAssured.given()
                .spec(baseSpec)
                .auth().oauth2(bearerToken)
                .body(jsonBody)
                .when().post(endpoint)
                .then().extract().response();
    }

    public Response put(String endpoint, String jsonBody) {
        return RestAssured.given().spec(baseSpec).body(jsonBody).when().put(endpoint).then().extract().response();
    }

    public Response delete(String endpoint) {
        return RestAssured.given().spec(baseSpec).when().delete(endpoint).then().extract().response();
    }
}
