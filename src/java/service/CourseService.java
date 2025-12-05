/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import java.util.List;
import model.ChatMessage;
import model.Course;
import model.Video;
import utils.GeminiClient;

/**
 *
 * @author ADMIN
 */
public class CourseService {

    private YouTubeService youtubeService = new YouTubeService();
    private GeminiClient geminiService = new GeminiClient();

    // Tạo một phiên học mới, chưa lưu vào DB
    public Course createLearningSession(String query) throws Exception {
        Course course = new Course();
        course.setId(System.currentTimeMillis()); // ID tạm thời
        course.setTitle("Học làm " + query);

        // 1. Lấy video
        course.setVideos(youtubeService.searchVideos(query));

        // 2. Lấy lời chào từ AI
        String initialPrompt = "Bắt đầu một khóa học handmade về '" + query + "'. Hãy viết một lời chào mừng và giới thiệu ngắn gọn, thân thiện.";
        String welcomeMessage = geminiService.sendPrompt(initialPrompt);
        course.getChatHistory().add(new ChatMessage(ChatMessage.Sender.AI, welcomeMessage));

        return course;
    }
    // Thêm các phương thức khác sau: saveCourse, getCourseById...
}
