import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SerializationTest {

    @Test
    public void createPostUsingPojo() {

        Post post = new Post();

        post.setTitle("Internet Issue");
        post.setBody("Customer reported slow internet");
        post.setUserId(1);

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType("application/json")
                .body(post)

                .when()
                .post("/posts")

                .then()
                .log().all()
                .statusCode(201)
                .body("title", equalTo("Internet Issue"))
                .body("userId", equalTo(1));
    }
}
