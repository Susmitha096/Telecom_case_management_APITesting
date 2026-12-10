package tests;
import pojo.User;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class DeserializationTest {

    @Test
    public void getUserDetails() {

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")

                        .when()
                        .get("/users/1");

        User user = response.as(User.class);

        System.out.println("User ID: " + user.getId());
        System.out.println("User Name: " + user.getName());
        System.out.println("User Email: " + user.getEmail());
    }
}
