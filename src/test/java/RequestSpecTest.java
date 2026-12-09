import org.testng.annotations.Test;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class RequestSpecTest {
    RequestSpecification requestSpec =
            new RequestSpecBuilder()
                    .setBaseUri("https://jsonplaceholder.typicode.com")
                    .setContentType("application/json")
                    .build();
    ResponseSpecification responseSpec =
            new ResponseSpecBuilder()
                    .expectStatusCode(200)
                    .build();

    @Test
    public void getPostDetails() {

        given()
                .spec(requestSpec)

                .when()
                .get("/posts/1")

                .then()
                .log().all()
                .spec(responseSpec)
                .body("id", equalTo(1));
    }
}
