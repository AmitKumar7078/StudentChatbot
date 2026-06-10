package service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GeminiService {
    private static final String API_KEY =
    System.getenv().getOrDefault("GEMINI_API_KEY", "YOUR_GEMINI_API_KEY");
    private static final String ENDPOINT =
"https://generativelanguage.googleapis.com/v1/models/gemini-2.0-flash:generateContent?key=" + API_KEY;

    public String ask(String prompt) {
        if ("YOUR_GEMINI_API_KEY".equals(API_KEY)) {
            return "Gemini API key is not configured. Set GEMINI_API_KEY in your environment to enable AI features.";
        }

        try {
            JsonObject body = new JsonObject();
            JsonArray contents = new JsonArray();
            JsonObject part = new JsonObject();
            part.addProperty("text", prompt);
            JsonObject content = new JsonObject();
            content.add("parts", new JsonArray());
            content.getAsJsonArray("parts").add(part);
            contents.add(content);
            body.add("contents", contents);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ENDPOINT))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 400) {
                return "Gemini API request failed: " + response.body();
            }

            JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonArray candidates = root.getAsJsonArray("candidates");
            JsonObject first = candidates.get(0).getAsJsonObject();
            JsonObject contentObj = first.getAsJsonObject("content");
            JsonArray parts = contentObj.getAsJsonArray("parts");
            return parts.get(0).getAsJsonObject().get("text").getAsString();
        } catch (Exception e) {
            return "AI service error: " + e.getMessage();
        }
    }
}
