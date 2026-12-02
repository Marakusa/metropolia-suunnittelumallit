package Facade;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

// The original client before the facade: it handles HTTP and JSON by itself.
public class JokeClient {
    public String getRandomJoke() throws Exception {
        String json = getJsonFromApi("https://api.chucknorris.io/jokes/random");
        return extractJokeFromJson(json);
    }

    private String getJsonFromApi(String apiUrl) throws Exception {
        URL url = new URI(apiUrl).toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                content.append(line);
            }
            return content.toString();
        } finally {
            con.disconnect();
        }
    }

    private String extractJokeFromJson(String json) throws Exception {
        JSONParser parser = new JSONParser();
        JSONObject jsonObject = (JSONObject) parser.parse(json);
        return (String) jsonObject.get("value");
    }

    public static void main(String[] args) {
        try {
            System.out.println(new JokeClient().getRandomJoke());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
