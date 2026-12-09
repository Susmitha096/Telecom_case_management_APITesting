
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiChainingTest {

    @Test
    public void verifyApiChaining() {

        // Step 1: First API - Get User ID
        int userId = given()
                .baseUri("https://jsonplaceholder.typicode.com")

                .when()
                .get("/users/1")

                .then()
                .statusCode(200)
                .extract()
                .path("id");

        System.out.println("Captured User ID: " + userId);

        // Step 2: Second API - Use captured ID
        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .pathParam("id", userId)

                .when()
                .get("/users/{id}")

                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("username", equalTo("Bret"));
    }
}
