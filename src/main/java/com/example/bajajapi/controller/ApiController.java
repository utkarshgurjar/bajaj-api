package com.example.bajajapi.controller;

import com.example.bajajapi.model.StatusResponse;
import com.example.bajajapi.model.TransformationRequest;
import com.example.bajajapi.model.TransformationResponse;
import org.springframework.core.SpringVersion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow requests from any frontend origin
public class ApiController {

    private final long startTime = System.currentTimeMillis();
    private final ConcurrentLinkedQueue<TransformationResponse> history = new ConcurrentLinkedQueue<>();
    private static final int MAX_HISTORY_SIZE = 30;

    @GetMapping("/status")
    public ResponseEntity<StatusResponse> getStatus() {
        long uptimeMs = System.currentTimeMillis() - startTime;
        String uptime = formatUptime(uptimeMs);
        String javaVersion = System.getProperty("java.version");
        String springVersion = SpringVersion.getVersion();

        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        double memoryUsagePct = (double) usedMemory / totalMemory * 100.0;

        StatusResponse status = new StatusResponse(
                "healthy",
                uptime,
                javaVersion,
                springVersion,
                Math.round(memoryUsagePct * 100.0) / 100.0,
                totalMemory
        );

        return ResponseEntity.ok(status);
    }

    @PostMapping("/transform")
    public ResponseEntity<TransformationResponse> transformText(@RequestBody TransformationRequest request) {
        if (request == null || request.getText() == null || request.getType() == null) {
            TransformationResponse errRes = new TransformationResponse(
                    null, null, null, false, "Invalid payload. 'text' and 'type' are required."
            );
            return ResponseEntity.badRequest().body(errRes);
        }

        String original = request.getText();
        String type = request.getType().toLowerCase();
        String transformed = "";
        boolean success = true;
        String errorMsg = null;

        try {
            switch (type) {
                case "uppercase":
                    transformed = original.toUpperCase();
                    break;
                case "lowercase":
                    transformed = original.toLowerCase();
                    break;
                case "reverse":
                    transformed = new StringBuilder(original).reverse().toString();
                    break;
                case "base64":
                    transformed = Base64.getEncoder().encodeToString(original.getBytes(StandardCharsets.UTF_8));
                    break;
                case "wordcount":
                    if (original.trim().isEmpty()) {
                        transformed = "0 words";
                    } else {
                        String[] words = original.trim().split("\\s+");
                        transformed = words.length + (words.length == 1 ? " word" : " words");
                    }
                    break;
                default:
                    success = false;
                    errorMsg = "Unknown transformation type: '" + type + "'. Supported types: uppercase, lowercase, reverse, base64, wordcount";
                    break;
            }
        } catch (Exception e) {
            success = false;
            errorMsg = "Error processing transformation: " + e.getMessage();
        }

        TransformationResponse response = new TransformationResponse(
                original,
                success ? transformed : null,
                request.getType(),
                success,
                errorMsg
        );

        // Add to history and prune if too large
        history.add(response);
        while (history.size() > MAX_HISTORY_SIZE) {
            history.poll();
        }

        if (!success) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<TransformationResponse>> getHistory() {
        List<TransformationResponse> list = new ArrayList<>(history);
        Collections.reverse(list); // return latest first
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/history")
    public ResponseEntity<Map<String, String>> clearHistory() {
        history.clear();
        Map<String, String> response = new HashMap<>();
        response.put("message", "History cleared successfully");
        return ResponseEntity.ok(response);
    }

    private String formatUptime(long ms) {
        long seconds = ms / 1000;
        long s = seconds % 60;
        long m = (seconds / 60) % 60;
        long h = (seconds / (60 * 60)) % 24;
        long d = seconds / (60 * 60 * 24);

        if (d > 0) {
            return String.format("%dd %dh %dm %ds", d, h, m, s);
        } else if (h > 0) {
            return String.format("%dh %dm %ds", h, m, s);
        } else if (m > 0) {
            return String.format("%dm %ds", m, s);
        } else {
            return s + "s";
        }
    }
}
