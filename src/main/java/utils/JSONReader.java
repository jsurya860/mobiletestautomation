package utils;

import org.apache.commons.io.FileUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;

public class JSONReader {

    public static JSONObject getJsonData() throws IOException, ParseException {
        // Pass the path of the testdata.json file
        File filename = new File("resources/TestData/testdata.json");
        // Convert JSON file into string
        String json = FileUtils.readFileToString(filename, "UTF-8");
        // Parse the string to object
        Object obj = new JSONParser().parse(json);
        // Cast to JSONObject
        return (JSONObject) obj;
    }

    public static String getTestData(String key) throws IOException, ParseException {
        return (String) getJsonData().get(key);
    }

    public static JSONArray getJsonArray(String key) throws IOException, ParseException{
        JSONObject jsonObject = getJsonData();
        JSONArray jsonArray = (JSONArray) jsonObject.get(key);
        return jsonArray;
    }
}