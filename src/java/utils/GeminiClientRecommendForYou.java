package utils;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

public class GeminiClientRecommendForYou {
    private static final String API_KEY = "AIzaSyDX5W_ob9hvmgJfkdO7hbwP67jVUzYnVbg"; // Replace with a valid API key

    public static String sendPrompt(String prompt) throws IOException {
        URL url = new URL("https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key=" + API_KEY);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        conn.setDoOutput(true);

        String requestBody = new JSONObject()
            .put("contents", new JSONArray().put(
                new JSONObject().put("parts", new JSONArray().put(
                    new JSONObject().put("text", prompt)
                ))
            ))
            .toString();

        System.out.println("Request body: " + requestBody);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(requestBody.getBytes("UTF-8"));
        }

        int responseCode = conn.getResponseCode();
        InputStream inputStream = (responseCode >= 200 && responseCode < 300)
                ? conn.getInputStream()
                : conn.getErrorStream();

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        if (responseCode != 200) {
            return "Lỗi từ server Gemini: " + response;
        }

        try {
            System.out.println("Raw API response: " + response.toString());
            JSONObject jsonResponse = new JSONObject(response.toString());

            if (jsonResponse.has("error")) {
                JSONObject error = jsonResponse.getJSONObject("error");
                return "Lỗi từ API: " + error.getString("message");
            }

            if (!jsonResponse.has("candidates")) {
                return "Lỗi: Không tìm thấy 'candidates' trong phản hồi.";
            }

            JSONArray candidates = jsonResponse.getJSONArray("candidates");
            if (candidates.length() == 0) {
                return "Lỗi: Không có dữ liệu trong 'candidates'.";
            }

            JSONObject candidate = candidates.getJSONObject(0);
            if (!candidate.has("content")) {
                return "Lỗi: Không tìm thấy 'content' trong candidate.";
            }

            JSONObject content = candidate.getJSONObject("content");
            if (!content.has("parts")) {
                return "Lỗi: Không tìm thấy 'parts' trong content.";
            }

            JSONArray parts = content.getJSONArray("parts");
            if (parts.length() == 0) {
                return "Lỗi: Không có dữ liệu trong 'parts'.";
            }

            return parts.getJSONObject(0).getString("text").replace("\\n", "\n").replace("\\\"", "\"");
        } catch (Exception e) {
            e.printStackTrace();
            return "Lỗi khi phân tích phản hồi: " + e.getMessage();
        }
    }
}

