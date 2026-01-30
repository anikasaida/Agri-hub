package bd.edu.seu.agrihub.farmerService;

import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

@Service
public class WeatherService {

    public Map<String, Object> getTodayWeather() {

        try {
            String url = "https://wttr.in/Dhaka?format=j1";
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body());

            JsonNode current = root.path("current_condition").get(0);

            Map<String, Object> data = new HashMap<>();
            data.put("city", "Dhaka");
            data.put("temp", current.path("temp_C").asInt());
            data.put("humidity", current.path("humidity").asInt());
            data.put("condition", current.path("weatherDesc").get(0).path("value").asText());

            return data;

        } catch (Exception e) {
            return Map.of(
                    "city", "Dhaka",
                    "temp", "N/A",
                    "humidity", "N/A",
                    "condition", "Unavailable"
            );
        }
    }
}
