package base;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIClient {
    public static Response get(String endpoint) {
        return RestAssured.given()
                .baseUri(ConfigManager.get("baseUrl"))
                .get(endpoint)
                .then().extract().response();
    }

    public static Response post(String endpoint, Object body) {
        return RestAssured.given()
                .baseUri(ConfigManager.get("baseUrl"))
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint)
                .then().extract().response();
    }
}
