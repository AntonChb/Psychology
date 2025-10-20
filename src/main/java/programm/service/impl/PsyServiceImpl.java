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
import java.util.concurrent.ConcurrentHashMap;

@Data
@Service
@AllArgsConstructor
public class PsyServiceImpl implements PsyService {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final NeuralNetConfig neuralNetConfig;
    private final Promt promt;

    private final Map<String, List<Map<String, String>>> userConversations = new ConcurrentHashMap<>();

    @Override
    public String getRequestPsy(String request, String userId) {
        try {
            List<Map<String, String>> messages = userConversations.computeIfAbsent(userId, k -> new ArrayList<>());

            if (messages.isEmpty()) {
                // Первое сообщение - добавляем системный промт
                Map<String, String> systemMessage = new HashMap<>();
                systemMessage.put("role", "system");
                systemMessage.put("content", promt.getPromtPsy());
                messages.add(systemMessage);
            }

            // Добавляем сообщение пользователя
            Map<String, String> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", request);
            messages.add(userMessage);

            String jsonRequestBody = createApiRequestBodyWithHistory(messages);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(neuralNetConfig.getUrl()))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + neuralNetConfig.getKey())
                    .POST(HttpRequest.BodyPublishers.ofString(jsonRequestBody))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String aiResponse = extractResponseFromApi(response.body());

                // Сохраняем ответ AI в историю
                Map<String, String> assistantMessage = new HashMap<>();
                assistantMessage.put("role", "assistant");
                assistantMessage.put("content", aiResponse);
                messages.add(assistantMessage);

                return aiResponse;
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

    private String createApiRequestBodyWithHistory(List<Map<String, String>> messages) throws IOException {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-chat");
        requestBody.put("messages", messages);
        requestBody.put("max_tokens", 5000);

        return objectMapper.writeValueAsString(requestBody);
    }

    // Метод для очистки истории
    public void clearConversationHistory(String userId) {
        userConversations.remove(userId);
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

    @Override
    public String getRequest(String request) {
        return "";
    }
}