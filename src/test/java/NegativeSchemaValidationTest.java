
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.not;

public class NegativeSchemaValidationTest {

    @Test
    public void validateInvalidUserSchema() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users/1")
                .then()
                .log().all()
                .statusCode(200)
                .body(not(matchesJsonSchemaInClasspath(
                        "schemas/user-negative-schema.json"
                )));
    }
}
