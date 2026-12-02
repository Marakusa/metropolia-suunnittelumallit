package Facade;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

// Facade: hides HTTP requests, response reading and JSON parsing behind one method.
public class ApiFacade {
    private static final int TIMEOUT_MS = 10_000;

    public String getAttributeValueFromJson(String urlString, String attributeName)
            throws IllegalArgumentException, IOException {
        String json = fetchJson(urlString);

        Object root;
        try {
            root = new JSONParser().parse(json);
        } catch (ParseException e) {
            throw new IOException("Response is not valid JSON", e);
        }

        Object value = findAttribute(root, attributeName);
        if (value == null) {
            throw new IllegalArgumentException("Attribute '" + attributeName + "' not found");
        }
        return String.valueOf(value);
    }

    private String fetchJson(String urlString) throws IOException {
        URL url;
        try {
            url = new URI(urlString).toURL();
        } catch (URISyntaxException | IllegalArgumentException | java.net.MalformedURLException e) {
            throw new IOException("Invalid URL: " + urlString, e);
        }

        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        try {
            con.setRequestMethod("GET");
            con.setConnectTimeout(TIMEOUT_MS);
            con.setReadTimeout(TIMEOUT_MS);

            int status = con.getResponseCode();
            if (status < 200 || status >= 300) {
                throw new IOException("HTTP request failed: " + status);
            }

            try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    content.append(line);
                }
                return content.toString();
            }
        } finally {
            con.disconnect();
        }
    }

    // Checks the object's own keys first, then searches nested objects and arrays.
    private Object findAttribute(Object node, String name) {
        if (node instanceof JSONObject obj) {
            if (obj.containsKey(name)) {
                return obj.get(name);
            }
            for (Object child : obj.values()) {
                Object found = findAttribute(child, name);
                if (found != null) return found;
            }
        } else if (node instanceof JSONArray array) {
            for (Object child : array) {
                Object found = findAttribute(child, name);
                if (found != null) return found;
            }
        }
        return null;
    }
}
