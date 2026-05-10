package app.service;

import org.springframework.stereotype.Service;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class ImageUrlFetcherService {
    
    /**
     * Fetch image URL from Unsplash based on keywords
     * No API key needed for basic usage
     */
    public String getImageUrlFromUnsplash(String keyword) {
        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            // Returns a random image matching the keyword
            return "https://source.unsplash.com/500x400/?" + encodedKeyword;
        } catch (Exception e) {
            return getFallbackImageUrl();
        }
    }
    
    /**
     * Fetch image URL from Pixabay (alternative)
     * Free to use without API key
     */
    public String getImageUrlFromPixabay(String keyword) {
        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            // Random image from Pixabay
            return "https://pixabay.com/api/images/search?q=" + encodedKeyword + "&image_type=photo&per_page=1&safesearch=true";
        } catch (Exception e) {
            return getFallbackImageUrl();
        }
    }
    
    /**
     * Fetch random photos with high resolution
     */
    public String getRandomPhotoUrl() {
        return "https://picsum.photos/500/400?random=" + System.currentTimeMillis();
    }
    
    /**
     * Fallback image URL
     */
    private String getFallbackImageUrl() {
        return "https://via.placeholder.com/500x400?text=BTS+Image";
    }
}
