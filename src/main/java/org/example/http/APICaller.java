package org.example.http;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;

public class APICaller {
    private String API_KEY;
    private final HttpClient CLIENT = HttpClient.newHttpClient();

    public static APICaller instance;

    private APICaller() {
        Dotenv dotenv = Dotenv.load();
        API_KEY = dotenv.get("API_KEY");
    }

    public static APICaller getInstance() {
        if (instance == null) {
            instance = new APICaller();
        }
        return instance;
    }

    private String getString(String endpoint, APIParams params) {
        try {
            HttpRequest req = HttpRequest.newBuilder()
                    .GET()
                    .header("Authorization", "Bearer " + API_KEY)
                    .uri(new URI(endpoint + params.buildQString()))
                    .build();
            HttpResponse<String> response = CLIENT.send(req, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (URISyntaxException | IOException | InterruptedException e) {
            return "";
        }
    }

    public String searchLatest(APILatestParams params) {
        final String ENDPOINT = "https://api.currentsapi.services/v2/latest-news";
        return getString(ENDPOINT, params);
    }

    public String search(APISearchParams params) {
        final String ENDPOINT = "https://api.currentsapi.services/v2/search";
        return getString(ENDPOINT, params);
    }
}
