package org.example;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class AIService {

    private static final String API_KEY = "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";

    public static String ask(String prompt) {
        try {
            URL url = new URL("https://api.groq.com/openai/v1/chat/completions");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String body = "{\"model\":\"llama-3.1-8b-instant\",\"messages\":[{\"role\":\"user\",\"content\":\"" +
                    prompt.replace("\"", "'").replace("\n", "\\n") +
                    "\"}]}";

            conn.getOutputStream().write(body.getBytes());

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            conn.getResponseCode() >= 400
                                    ? conn.getErrorStream()
                                    : conn.getInputStream()
                    )
            );

            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            return sb.toString();

        } catch (Exception e) {
            return "";
        }
    }
}