package bd.edu.seu.agrihub.renterModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RenterProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
    private String nickName;
    private String gender;
    private String country;
    private String language;
    private String timeZone;
    private String profileImage;
}
