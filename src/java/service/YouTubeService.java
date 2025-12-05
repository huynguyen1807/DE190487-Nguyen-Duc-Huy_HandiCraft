/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.youtube.YouTube;
import com.google.api.services.youtube.model.SearchListResponse;
import com.google.api.services.youtube.model.SearchResult;
import java.util.ArrayList;
import java.util.List;
import model.Video;
/**
 *
 * @author ADMIN
 */
public class YouTubeService {
    private static final String API_KEY = "AIzaSyDun68s86qHMBy35N83UhjwrX17snUlo3M";

    public List<Video> searchVideos(String query) throws Exception {
        YouTube youtube = new YouTube.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                null
        ).setApplicationName("HandmadeLearning").build();
        
        YouTube.Search.List search = youtube.search().list(java.util.Arrays.asList("id", "snippet"));

        search.setKey(API_KEY);
        search.setQ(query + " handmade tutorial");
        search.setType(java.util.Arrays.asList("video"));
        search.setMaxResults(5L);

        SearchListResponse response = search.execute();
        
        // --- PHẦN SỬA LỖI QUAN TRỌNG NẰM Ở ĐÂY ---
        
        // 1. Khởi tạo một danh sách rỗng để chứa kết quả
        List<Video> videoList = new ArrayList<>();
        
        // 2. Lấy danh sách kết quả thô từ response
        List<SearchResult> searchResults = response.getItems();

        if (searchResults != null) {
            // 3. Duyệt qua từng kết quả thô
            for (SearchResult item : searchResults) {
                // Trích xuất thông tin cần thiết
                String videoId = item.getId().getVideoId();
                String title = item.getSnippet().getTitle();
                String thumbnailUrl = item.getSnippet().getThumbnails().getHigh().getUrl();

                // 4. Tạo đối tượng Video từ thông tin đã trích xuất
                Video video = new Video(videoId, title, thumbnailUrl);
                
                // 5. Thêm đối tượng Video vào danh sách
                videoList.add(video);
            }
        }
        
        // 6. Trả về danh sách các đối tượng Video, không phải String
        return videoList;
    }
}
