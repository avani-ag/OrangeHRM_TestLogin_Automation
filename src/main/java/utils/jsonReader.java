package utils;

import org.apache.commons.io.FileUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.File;
import java.io.FileReader;

/**
 * Utility class for reading JSON test data.
 */
public class jsonReader {

    /**
     * Reads a JSONArray from the JSON file by key
     *
     * @param filePath - Path of JSON file
     * @param key      - Key name (validLogins / invalidLogins / edgeLogins)
     * @return JSONArray for given key
     */
    public static JSONArray readJSONArray(String filePath, String key) {
        try {
            File file = new File(filePath);
            String stringFile = FileUtils.readFileToString(file, "UTF-8");
            JSONParser parser = new JSONParser();

            JSONObject testData = (JSONObject) parser.parse(stringFile);

            JSONArray testCase = (JSONArray) testData.get(key);

            return testCase;


        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON data: " + e.getMessage(), e);
        }
    }
}
