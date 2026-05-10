package app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String category; // Music Video, Vlog, Documentary, etc.
    private String releaseDate;
    
    @Column(columnDefinition = "LONGTEXT")
    private String description;
    
    private String youtubeUrl;
    private String thumbnailUrl;
    private String duration;
    private Long views;
}
