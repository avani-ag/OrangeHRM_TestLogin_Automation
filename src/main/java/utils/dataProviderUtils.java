package utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.util.List;

public class dataProviderUtils {

    public static Object[][] getData(String filePath, String key, List<String> cols) {


        JSONArray fetched_array = jsonReader.readJSONArray(filePath, key);


        Object[][] data = new Object[fetched_array.size()][cols.size()];
        int rowsSize = fetched_array.size();
        int colSize = cols.size();


        for (int i = 0; i < rowsSize; i++) {
            JSONObject obj = (JSONObject) fetched_array.get(i);

            for (int j = 0; j < colSize; j++) {
                String colName = cols.get(j);       // current column name
                Object value = obj.get(colName);    // fetch value by key
                data[i][j] = value;                 // put into 2D array
            }
        }

        return data;
    }
}
