package endpoints;

import base.APIClient;
import io.restassured.response.Response;
import models.User;

public class UserEndpoints {
    private static final String USERS = "/users";

    // GET all users
    public static Response getAllUsers() {
        return APIClient.get(USERS);
    }

    // CREATE user
    public static Response createUser(User user) {
        return APIClient.post(USERS, user);
    }

    // GET user by ID
    public static Response getUserById(int id) {
        return APIClient.get(USERS + "/" + id);
    }

    // UPDATE user by ID
    public static Response updateUser(int id, User user) {
        return APIClient.post(USERS + "/" + id, user);
        // If your API supports PUT/PATCH, replace with ApiClient.put(...)
    }

    // DELETE user by ID
    public static Response deleteUser(int id) {
        return APIClient.post(USERS + "/" + id + "/delete", null);
        // If your API supports DELETE, replace with ApiClient.delete(...)
    }
}
