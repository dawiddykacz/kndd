package pl.dykacz.rpgmanager.api;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;

public class Connector {

    public void sendRequest(String name, int level, double exp) throws IOException, InterruptedException {
        String url = String.format(Locale.US, "http://localhost:8081/stats?name=%s&level=%d&exp=%f", name, level, exp);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            ObjectMapper mapper = new ObjectMapper();
            PlayerDTO player = mapper.readValue(response.body(), PlayerDTO.class);
            System.out.println(player);
        }
    }
}
