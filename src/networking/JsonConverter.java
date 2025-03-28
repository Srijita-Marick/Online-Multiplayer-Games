package networking;

import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class JsonConverter {

    // Convert data to JSON (sending response)
    public static String toJson(String type, Map<String, Object> data) {
        JSONObject json = new JSONObject();
        json.put("type", type);

        for (Map.Entry<String, Object> entry : data.entrySet()) {
            json.put(entry.getKey(), entry.getValue());
        }
        return json.toString();
    }

    // Convert JSON to data (processing request)
    public static Map<String, Object> fromJson(String jsonString) {
        JSONObject json = new JSONObject(jsonString);
        Map<String, Object> data = new HashMap<>();

        for (String key : json.keySet()) {
            data.put(key, json.get(key));
        }
        return data;
    }
}
//commit
