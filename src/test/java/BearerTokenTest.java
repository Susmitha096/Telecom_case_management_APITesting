
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BearerTokenTest {

    @Test
    public void verifyBearerToken() {

        String token = "your_access_token";

        given()
                .baseUri("https://httpbin.org")
                .header("Authorization", "Bearer " + token)

                .when()
                .get("/bearer")

                .then()
                .log().all()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .body("token", equalTo(token));
    }
    @Test
    public void verifyMissingBearerToken() {

        given()
                .baseUri("https://httpbin.org")

                .when()
                .get("/bearer")

                .then()
                .log().all()
                .statusCode(401);
    }
}
