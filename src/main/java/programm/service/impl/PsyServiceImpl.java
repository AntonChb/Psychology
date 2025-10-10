package programm.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import programm.conf.NeuralNetConfig;
import programm.model.Promt;
import programm.service.PsyService;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Service
@AllArgsConstructor
public class PsyServiceImpl implements PsyService {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final NeuralNetConfig neuralNetConfig;
    private final Promt promt;

    @Override
    public String getRequest(String request) {
        return "saa";
    }

    @Override
    public String getRequestPsy(String request) {
        try {
            String jsonRequestBody = createApiRequestBody(promt.getPromtPsy() + " " + request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(neuralNetConfig.getUrl()))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + neuralNetConfig.getKey())
                    .POST(HttpRequest.BodyPublishers.ofString(jsonRequestBody))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return extractResponseFromApi(response.body());
            } else {
                System.err.println("API Error. Status: " + response.statusCode() + ", Body: " + response.body());
                return "Извините, сейчас я не могу ответить.";
            }
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Request failed: " + e.getMessage());
            return "Произошла техническая ошибка.";
        }
    }

    private String createApiRequestBody(String userRequest) throws IOException {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-chat");

        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", userRequest);
        messages.add(message);

        requestBody.put("messages", messages);
        requestBody.put("max_tokens", 100);

        return objectMapper.writeValueAsString(requestBody);
    }

    private String extractResponseFromApi(String apiResponseBody) throws IOException {
        JsonNode rootNode = objectMapper.readTree(apiResponseBody);

        JsonNode choicesNode = rootNode.path("choices");
        if (choicesNode.isArray() && choicesNode.size() > 0) {
            JsonNode messageNode = choicesNode.get(0).path("message");
            JsonNode contentNode = messageNode.path("content");

            if (!contentNode.isMissingNode() && !contentNode.asText().isEmpty()) {
                return contentNode.asText();
            }
        }

        return "Не удалось получить текстовый ответ от нейросети.";
    }
}