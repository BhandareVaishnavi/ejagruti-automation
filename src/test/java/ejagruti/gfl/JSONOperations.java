package ejagruti.gfl;

import com.jayway.jsonpath.JsonPath;
import java.io.File;

public class JSONOperations {

    public static String evaluateJSONExpression(String JSONPathExpression, String JSONFilePath) {
        try {
            File jsonFile = new File(System.getProperty("user.dir") + JSONFilePath);
            return JsonPath.read(jsonFile, JSONPathExpression);
        } catch (Exception e) {
            System.out.println("-----------------Unable to read JSON Path: " + e.getMessage());
            return null;
        }
    }
    public static void main(String[] args) {
        String xpath = JSONOperations.evaluateJSONExpression("$.calculator_page.processing_message", "/src/test/resources/OR/en.json");
        System.out.println("XPath: " + xpath);
    }
}
