package app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "concerts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Concert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String date;
    private String location;
    private String city;
    private String country;
    
    @Column(columnDefinition = "LONGTEXT")
    private String description;
    
    private String ticketUrl;
    private String imageUrl;
    private String venue;
}
