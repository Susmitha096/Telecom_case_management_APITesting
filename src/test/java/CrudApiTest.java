
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CrudApiTest {

    String baseUrl = "https://jsonplaceholder.typicode.com";

    @Test
    public void createPost() {

        given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body("{\"title\":\"Internet Issue\","
                        + "\"body\":\"Customer complaint\","
                        + "\"userId\":1}")

                .when()
                .post("/posts")

                .then()
                .log().all()
                .statusCode(201)
                .body("title", equalTo("Internet Issue"));
    }

    @Test
    public void getPost() {

        given()
                .baseUri(baseUrl)

                .when()
                .get("/posts/1")

                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(1));
    }

    @Test
    public void updatePost() {

        given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body("{\"id\":1,"
                        + "\"title\":\"Issue Resolved\","
                        + "\"body\":\"Customer issue resolved\","
                        + "\"userId\":1}")

                .when()
                .put("/posts/1")

                .then()
                .log().all()
                .statusCode(200)
                .body("title", equalTo("Issue Resolved"));
    }

    @Test
    public void deletePost() {

        given()
                .baseUri(baseUrl)

                .when()
                .delete("/posts/1")

                .then()
                .log().all()
                .statusCode(200);
    }
}
