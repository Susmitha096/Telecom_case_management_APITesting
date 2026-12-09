package tests;

import base.BaseTest;
import org.testng.annotations.Listeners;
import utils.ApiUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

import static org.hamcrest.Matchers.*;
@Listeners(listeners.ExtentReportListener.class)
public class UsersApiTest extends BaseTest {

    @Test
    public void getUserDetails() {

        Response response =
                ApiUtils.getRequest(requestSpec, "/users/1");

        response.then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("username", equalTo("Bret"))
                .body("email", equalTo("Sincere@april.biz"));
        long responseTime = response.getTime();

        System.out.println("Response Time: " + responseTime + " ms");

        Assert.assertTrue(responseTime < 3000,
                "API response time exceeded 3 seconds");
    }

}