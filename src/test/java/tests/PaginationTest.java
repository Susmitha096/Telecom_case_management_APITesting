
package tests;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class PaginationTest {

    @Test
    public void validatePagination() {

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .queryParam("_page", 1)
                        .queryParam("_limit", 10)
                        .when()
                        .get("/posts")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println("Response:");
        response.prettyPrint();

        System.out.println("Records count: "
                + response.jsonPath().getList("$").size());
    }
}
