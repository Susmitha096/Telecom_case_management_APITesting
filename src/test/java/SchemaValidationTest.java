import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class SchemaValidationTest {

    @Test
    public void validateUserSchema() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")

                .when()
                .get("/users/1")

                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath(
                        "schemas/user-schema.json"
                ));
    }
}