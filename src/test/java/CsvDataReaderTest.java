import org.testng.annotations.Test;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CsvDataReaderTest {

    @Test
    public void verifyUsersFromCSV() throws IOException {

        BufferedReader reader =
                new BufferedReader(new FileReader("test-data/users.csv"));

        String line;
        reader.readLine(); // Skip header

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            int userId = Integer.parseInt(data[0]);
            String expectedUsername = data[1];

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

        reader.close();
    }
}