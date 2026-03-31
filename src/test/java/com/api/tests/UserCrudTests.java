package com.api.tests;

import com.api.base.BaseTest;
import com.api.constants.Endpoints;
import com.api.models.UserRequest;
import com.api.models.UserResponse;
import com.api.spec.SpecBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserCrudTests extends BaseTest {

    @Test(priority = 1, description = "Create a new User via POST")
    public void testCreateUser() {
        UserRequest requestPayload = new UserRequest("Nenad", "NenadQA");

        Response response = given()
                .spec(SpecBuilder.getRequestSpec())
                .body(requestPayload)
                .when()
                .post(Endpoints.USERS)
                .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(201)
                .extract().response();

        UserResponse userResponse = response.as(UserResponse.class);

        Assert.assertEquals(userResponse.getName(), requestPayload.getName());
        Assert.assertEquals(userResponse.getUsername(), requestPayload.getUsername());
        Assert.assertNotNull(userResponse.getId());

    }

    @Test(priority = 2, description = "Retrieve a static User details via GET")
    public void testGetUser() {
        // Reqres mock API doesn't persist POST payloads, so fetching the new ID returns 404
        // To demonstrate GET and schema validation, we fetch a pre-existing static ID (e.g., 2)
        Response response = given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 2)
                .when()
                .get(Endpoints.USER_BY_ID)
                .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("user-schema.json")) // Strict Validations
                .extract().response();

        int returnedId = response.jsonPath().getInt("id");
        Assert.assertEquals(returnedId, 2, "User ID doesn't match the requested ID!");
    }

    @Test(priority = 3, description = "Update User details via PUT", dependsOnMethods = "testCreateUser")
    public void testUpdateUser() {
        UserRequest updatePayload = new UserRequest("Nenad Updated", "NenadSenior");

        Response response = given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 1) // JSON placeholder returns 200 when updating existing post id, new IDs aren't fully stored
                .body(updatePayload)
                .when()
                .put(Endpoints.USER_BY_ID)
                .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(200)
                .extract().response();

        UserResponse userResponse = response.as(UserResponse.class);

        Assert.assertEquals(userResponse.getName(), updatePayload.getName());
        Assert.assertEquals(userResponse.getUsername(), updatePayload.getUsername());
    }

    @Test(priority = 4, description = "Delete the exact User via DELETE", dependsOnMethods = "testCreateUser")
    public void testDeleteUser() {
        given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 1)
                .when()
                .delete(Endpoints.USER_BY_ID)
                .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(200); // JSON Placeholder delete returns 200, not 204
    }
}
