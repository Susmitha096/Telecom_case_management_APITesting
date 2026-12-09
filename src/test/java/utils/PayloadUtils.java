
package utils;

import pojo.Case;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class PayloadUtils {

    // Payload for creating a new case
    public static Case createCasePayload() {

        Case telecomCase = new Case();

        telecomCase.setCustomerId(5001);
        telecomCase.setTitle("Network Issue");
        telecomCase.setDescription("Internet connection is unavailable");
        telecomCase.setStatus("Open");
        telecomCase.setPriority("High");

        return telecomCase;
    }

    // Payload for resolving an existing case
    public static Case resolveCasePayload() {

        Case telecomCase = new Case();

        telecomCase.setCaseId(101);
        telecomCase.setCustomerId(5001);
        telecomCase.setTitle("Network Issue");
        telecomCase.setDescription("Internet connection restored");
        telecomCase.setStatus("Resolved");
        telecomCase.setPriority("High");

        return telecomCase;
    }

    // Read test data from JSON file
    public static Case readCaseData() {

        ObjectMapper mapper = new ObjectMapper();

        try {
            return mapper.readValue(
                    new File("src/test/resources/testdata/case-data.json"),
                    Case.class
            );

        } catch (IOException e) {
            throw new RuntimeException("Unable to read test data", e);
        }
    }
}
