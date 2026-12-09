
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CsvDataProviderTest {

    @DataProvider(name = "csvUserData")
    public Object[][] getCsvData() throws IOException {

        List<Object[]> dataList = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader("test-data/users.csv"))) {

            String line;
            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int userId = Integer.parseInt(data[0]);
                String expectedUsername = data[1];

                dataList.add(new Object[]{userId, expectedUsername});
            }
        }

        return dataList.toArray(new Object[0][]);
    }

    @Test(dataProvider = "csvUserData")
    public void verifyUsers(int userId, String expectedUsername) {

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
