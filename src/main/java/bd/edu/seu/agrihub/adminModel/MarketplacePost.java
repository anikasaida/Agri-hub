package bd.edu.seu.agrihub.adminModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "marketplace_posts")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarketplacePost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private double price;
    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
