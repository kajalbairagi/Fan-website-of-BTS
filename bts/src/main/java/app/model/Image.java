package app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "images")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String category; // Concert, Photoshoot, Album, Event, etc.
    private String imageUrl;
    private String dateAdded;
    
    @Column(columnDefinition = "LONGTEXT")
    private String description;
    
    private String photographer;
}
