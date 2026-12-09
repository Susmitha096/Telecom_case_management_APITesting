
package utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class ApiUtils {

    public static Response getRequest(
            RequestSpecification requestSpec, String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .get(endpoint);
    }

    public static Response postRequest(
            RequestSpecification requestSpec,
            String endpoint, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .post(endpoint);
    }

    public static Response putRequest(
            RequestSpecification requestSpec,
            String endpoint, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .put(endpoint);
    }

    public static Response deleteRequest(
            RequestSpecification requestSpec, String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .delete(endpoint);
    }
}
