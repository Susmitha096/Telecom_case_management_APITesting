
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class OAuth2Test {

    @Test(enabled = false)
    public void verifyOAuth2Authentication() {

        String clientId = "your_client_id";
        String clientSecret = "your_client_secret";

        // Step 1: Generate access token
        String accessToken = given()
                .baseUri("https://your-auth-server.com")
                .auth()
                .preemptive()
                .basic(clientId, clientSecret)
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")

                .when()
                .post("/oauth/token")

                .then()

                .statusCode(200)
                .extract()
                .path("access_token");

        // Step 2: Use access token
        given()
                .baseUri("https://your-api.com")
                .auth()
                .oauth2(accessToken)

                .when()
                .get("/customers")

                .then()
                .log().all()
                .statusCode(200);
    }
}
