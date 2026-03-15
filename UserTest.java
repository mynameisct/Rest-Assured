package tests;

import base.BaseTest;
import endpoints.UserEndpoints;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import utils.AppLogger;
import utils.ReportManager;
import org.apache.logging.log4j.Logger;

public class UserTest extends BaseTest {
    private static final Logger log = AppLogger.getLogger(UserTest.class);

    @Test
    public void testGetUsers() {
        ReportManager.createTest("Get Users Test");
        ReportManager.logInfo(log, "Starting Get Users Test");

        Response res = UserEndpoints.getAllUsers();
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertTrue(res.jsonPath().getList("$").size() > 0, "User list is empty");
        ReportManager.logPass(log, "Verified status code 200 and non-empty list");
    }

    @Test
    public void testCreateUser() {
        ReportManager.createTest("Create User Test");
        ReportManager.logInfo(log, "Starting Create User Test");

        User user = new User("Chaitanya", "chai@test.com");
        Response res = UserEndpoints.createUser(user);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 201);
        Assert.assertEquals(res.jsonPath().getString("name"), "Chaitanya");
        ReportManager.logPass(log, "Verified status code 201 and correct name");
    }

    @Test
    public void testCreateUserWithoutEmail() {
        ReportManager.createTest("Create User Without Email Test");
        ReportManager.logInfo(log, "Starting Negative Test: Missing Email");

        User user = new User("NoEmailUser", null);
        Response res = UserEndpoints.createUser(user);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 400, "Expected Bad Request");
        ReportManager.logPass(log, "Verified status code 400 for missing email");
    }

    @Test
    public void testGetUserById() {
        ReportManager.createTest("Get User By ID Test");
        ReportManager.logInfo(log, "Starting Get User By ID Test");

        Response res = UserEndpoints.getUserById(1);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("id"), 1);
        ReportManager.logPass(log, "Verified status code 200 and correct ID");
    }

    @Test
    public void testGetUserByInvalidId() {
        ReportManager.createTest("Get User By Invalid ID Test");
        ReportManager.logInfo(log, "Starting Negative Test: Invalid ID");

        Response res = UserEndpoints.getUserById(9999);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 404, "Expected Not Found");
        ReportManager.logPass(log, "Verified status code 404 for invalid ID");
    }

    @Test
    public void testUpdateUser() {
        ReportManager.createTest("Update User Test");
        ReportManager.logInfo(log, "Starting Update User Test");

        User updatedUser = new User("UpdatedName", "updated@test.com");
        Response res = UserEndpoints.updateUser(1, updatedUser);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getString("name"), "UpdatedName");
        ReportManager.logPass(log, "Verified status code 200 and updated name");
    }

    @Test
    public void testDeleteUser() {
        ReportManager.createTest("Delete User Test");
        ReportManager.logInfo(log, "Starting Delete User Test");

        Response res = UserEndpoints.deleteUser(1);
        ReportManager.logInfo(log, "Response received: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 200);
        ReportManager.logPass(log, "Verified status code 200 for delete");
    }
}
