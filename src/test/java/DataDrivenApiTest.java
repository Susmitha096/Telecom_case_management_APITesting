import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DataDrivenApiTest {

    @DataProvider(name = "userData")
    public Object[][] getUserData() {

        return new Object[][] {
                {1},
                {2},
                {3},
                {4},
                {5}
        };
    }

    @Test(dataProvider = "userData")
    public void verifyUserDetails(int userId) {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .pathParam("id", userId)

                .when()
                .get("/users/{id}")

                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(userId));
    }
    @DataProvider(name = "userData1")
    public Object[][] getUserData1() {
        return new Object[][] {
                {1, "Bret"},
                {2, "Antonette"},
                {3, "Samantha"},
                {4, "Karianne"},
                {5, "Kamren"}
        };
    }

    @Test(dataProvider = "userData1")
    public void verifyUserDetails(int userId, String expectedUsername) {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .pathParam("id", userId)

                .when()
                .get("/users/{id}")

                .then()
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("username", equalTo(expectedUsername));
    }
}