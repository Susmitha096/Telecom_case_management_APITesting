
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BasicAuthTest {

    @Test
    public void verifyBasicAuthentication() {

        given()
                .baseUri("https://httpbin.org")
                .auth()
                .preemptive()
                .basic("user", "pass")

                .when()
                .get("/basic-auth/user/pass")

                .then()
                .log().all()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .body("user", equalTo("user"));
    }

    @Test
    public void verifyInvalidBasicAuthentication() {

        given()
                .baseUri("https://httpbin.org")
                .auth()
                .preemptive()
                .basic("user", "wrongpass")

                .when()
                .get("/basic-auth/user/pass")

                .then()
                .log().all()
                .statusCode(401);
    }
}
