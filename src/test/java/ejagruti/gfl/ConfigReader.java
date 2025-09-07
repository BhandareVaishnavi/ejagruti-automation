package ejagruti.gfl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Hashtable;
import org.json.JSONObject;
import ejagruti.pfl.Global;

public class ConfigReader {

    public static Hashtable<String, Object> storeAllConfigData(String environmentName) {
        Hashtable<String, Object> envData = new Hashtable<>();

        try {
            // Load JSON from file (e.g., config.json)
            File file = new File("src/test/resources/Config.Properties");
            String jsonString = new String(Files.readAllBytes(file.toPath()));

            // Parse the JSON
            JSONObject root = new JSONObject(jsonString);
            
            // Check if the environment exists
            if (!root.has(environmentName)) {
                System.out.println("Environment not found: " + environmentName);
                return envData; // return empty map
            }

            // Get the environment-specific object
            JSONObject envObject = root.getJSONObject(environmentName);

            // Populate the hashtable
            for (String key : envObject.keySet()) {
                envData.put(key, envObject.get(key));
            }

            // Assign to global 
            Global.dictConfig = envData;

        } catch (IOException e) {
            System.out.println("Error reading config file: " + e.getMessage());
        }

        return envData;
    }

    public static void main(String[] args) {
       
        Hashtable<String, Object> result = storeAllConfigData("sit_email");
        for (String key : result.keySet()) {
            System.out.println(key + " = " + result.get(key));
        }
    }
}