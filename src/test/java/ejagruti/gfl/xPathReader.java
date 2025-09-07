package ejagruti.gfl;

import ejagruti.pfl.Global;

public class xPathReader {

    public static String getRuntimeXPath(String objectLogicalName) {
    	// Example: login_page>>username → $.login_page.username
        try {
        	// Check if the format contains the '>>' separator (mandatory)
            if (!objectLogicalName.contains(">>")) {
                throw new IllegalArgumentException("-----------------Missing '>>' separator in: " + objectLogicalName);
            }

            // Convert the logical name format into a valid JSONPath expression
            // Example: "businessplan_page>>revenue_fields>>apr" becomes "$.businessplan_page.revenue_fields.apr"
            String jsonPath = "$." + objectLogicalName.replace(">>", ".");

            // Fetch XPath from JSON
            // Use the JSONOperations class to evaluate this path from the en.json file
            String xpath = Global.jsonoperation.evaluateJSONExpression(jsonPath, "/src/test/resources/OR/en.json");
            return xpath;

        } catch (Exception e) {
        	// Print error and return null if any exception occurs
            System.err.println("-----------------Error while fetching XPath for: " + objectLogicalName);
            e.printStackTrace();
            return null;
        }
    }
}
