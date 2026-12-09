
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ContractTest {

    @Test
    public void validateUserApiContract() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users/1")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", notNullValue())
                .body("id", instanceOf(Integer.class))
                .body("name", instanceOf(String.class))
                .body("email", instanceOf(String.class))
                .body("username", notNullValue());
    }
}
