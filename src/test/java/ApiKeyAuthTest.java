
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiKeyAuthTest {

    @Test
    public void verifyApiKey() {

        String apiKey = "abc123xyz";

        given()
                .baseUri("https://httpbin.org")
                .header("x-api-key", apiKey)

                .when()
                .get("/headers")

                .then()
                .log().all()
                .statusCode(200)
                .body("headers.X-Api-Key", equalTo(apiKey));
    }
}
