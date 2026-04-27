package com.techauthored.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/ai")
public class AiController {

    @Value("${deepseek.api.key:}")
    private String apiKey;

    @Value("${deepseek.api.url:https://api.deepseek.com/chat/completions}")
    private String apiUrl;

    @Value("${deepseek.model:deepseek-chat}")
    private String model;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping("/chat")
    public void chat(@RequestBody String requestBody, HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (apiKey == null || apiKey.isEmpty()) {
            response.setStatus(500);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"DeepSeek API key not configured\"}");
            return;
        }

        response.setContentType("text/event-stream;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-cache");
        response.setHeader("Connection", "keep-alive");

        // Parse and add model field
        JsonNode requestJson = objectMapper.readTree(requestBody);
        JsonNode messagesNode = requestJson.get("messages");

        if (messagesNode == null) {
            response.setStatus(400);
            response.getWriter().write("data: {\"error\": \"messages is required\"}\n\n");
            return;
        }

        String modifiedBody = String.format(
            "{\"model\":\"%s\",\"messages\":%s,\"stream\":true}",
            model,
            messagesNode.toString()
        );

        HttpURLConnection connection = null;
        BufferedReader reader = null;

        try {
            java.net.URL url = new java.net.URL(apiUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Authorization", "Bearer " + apiKey);
            connection.setRequestProperty("Accept", "text/event-stream");
            connection.setDoOutput(true);
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(60000);

            connection.getOutputStream().write(modifiedBody.getBytes(StandardCharsets.UTF_8));
            connection.getOutputStream().flush();

            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (Thread.currentThread().isInterrupted()) {
                        break;
                    }
                    response.getWriter().write(line + "\n");
                    response.getWriter().flush();
                }
            } else {
                response.setStatus(responseCode);
                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
                String error = reader.lines().collect(Collectors.joining());
                response.getWriter().write("data: " + error + "\n\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            response.getWriter().write("data: {\"error\": \"" + e.getMessage().replace("\"", "'") + "\"}\n\n");
        } finally {
            if (reader != null) {
                try { reader.close(); } catch (Exception ignored) {}
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    @GetMapping("/status")
    public ResponseEntity<java.util.Map<String, Object>> status() {
        java.util.Map<String, Object> result = java.util.Map.of(
            "configured", apiKey != null && !apiKey.isEmpty(),
            "model", model,
            "status", "ready"
        );
        return ResponseEntity.ok(result);
    }
}
