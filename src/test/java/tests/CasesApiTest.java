
package tests;

import org.testng.annotations.Test;
import pojo.Case;
import utils.PayloadUtils;
import base.BaseTest;
import listeners.TestListener;
import org.testng.annotations.Listeners;

import static io.restassured.RestAssured.*;

public class CasesApiTest extends BaseTest {

    String baseUrl = "https://jsonplaceholder.typicode.com";

    @Test
    public void createCase() {

        Case payload = PayloadUtils.readCaseData();

        given()
                .spec(requestSpec)
                .contentType("application/json")
                .body(payload)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .log().all();
    }

    @Test
    public void getCase() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void updateCase() {

        Case payload = PayloadUtils.resolveCasePayload();

        given()
                .spec(requestSpec)
                .contentType("application/json")
                .body(payload)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void deleteCase() {

        given()
                .spec(requestSpec)
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200)
                .log().all();
    }
}
