package app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "awards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Award {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String awardName;
    private String category;

    @Column(name = "award_year")
    private String year;
    private String awardingBody; // Grammy Awards, Billboard Music Awards, etc.
    
    @Column(columnDefinition = "LONGTEXT")
    private String description;
    
    private String imageUrl;
}
