package com.veeva.api.tests;

import com.veeva.api.client.ApiClient;
import com.veeva.core.utils.JsonUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DocumentApiCrudTest {
    private ApiClient apiClient;

    @BeforeClass
    public void setup() {
        String host = "jsonplaceholder" + "." + "typicode.com";
        apiClient = new ApiClient("https://" + host);
    }


    @Test(priority = 1, groups = {"smoke", "api"})
    public void verifyGetDocumentAndJsonSchema() {
        Response response = apiClient.get("/posts/1");

        Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP 200 OK");
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);

        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/postSchema.json"));
    }

    @Test(priority = 2, groups = {"regression", "api"})
    public void verifyCreateDocumentFromJsonFile() {
        String payload = JsonUtil.readJsonAsString("payloads/createPost.json");
        Response response = apiClient.postWithBearerAuth("/posts", "sample-veeva-token", payload);

        Assert.assertEquals(response.getStatusCode(), 201, "Expected HTTP 201 Created");
        Assert.assertEquals(response.jsonPath().getString("title"), "Veeva Vault Document Approval");
    }

    @Test(priority = 3, groups = {"regression", "api"})
    public void verifyUpdateAndDeleteDocument() {
        String updatedPayload = "{\"id\":1,\"title\":\"Approved Vault Doc\",\"body\":\"Updated\",\"userId\":101}";
        Response putResponse = apiClient.put("/posts/1", updatedPayload);
        Assert.assertEquals(putResponse.getStatusCode(), 200);

        Response deleteResponse = apiClient.delete("/posts/1");
        Assert.assertEquals(deleteResponse.getStatusCode(), 200);
    }
}
