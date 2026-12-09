
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UsersApiTest {

    @Test
    public void verifyUserDetails() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", not(emptyString()));
    }

    @Test
    public void verifyInvalidUserId() {
        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users/9999")
                .then()
                .log().all()
                .statusCode(404);
    }


    @Test
    public void createPost() {

        String requestBody = """
        {
            "title": "Internet not working",
            "body": "Customer reported internet connectivity issue",
            "userId": 1
        }
        """;

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType("application/json")
                .body(requestBody)

                .when()
                .post("/posts")

                .then()
                .statusCode(201)
                .body("title", equalTo("Internet not working"))
                .body("userId", equalTo(1));
    }

    @Test
    public void createPostWithoutTitle() {

        String requestBody = """
        {
            "body": "Internet connectivity issue",
            "userId": 1
        }
        """;

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201);
    }

    @Test
    public void updatePost() {

        String requestBody = """
        {
            "id": 1,
            "title": "Updated Internet Issue",
            "body": "Customer reported slow internet",
            "userId": 1
        }
        """;

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType("application/json")
                .body(requestBody)
                .when()
                .put("/posts/1")
                .then()
                .log().all()
                .statusCode(200)
                .body("title", equalTo("Updated Internet Issue"));
    }

    @Test
    public void updatePostTitle() {

        String requestBody = """
        {
            "title": "Internet Issue Resolved"
        }
        """;

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType("application/json")
                .body(requestBody)
                .when()
                .patch("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("Internet Issue Resolved"));
    }

    @Test
    public void deletePost() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")

                .when()
                .delete("/posts/1")

                .then()
                .log().all()
                .statusCode(200);
    }

}
