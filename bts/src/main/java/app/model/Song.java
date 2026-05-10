package app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "songs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Song {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String artist;
    private String album;
    private String releaseYear;
    private String duration;
    private String genre;
    
    @Column(columnDefinition = "LONGTEXT")
    private String description;
    
    private String youtubeUrl;
    private String spotifyUrl;
    private String imageUrl;
}
