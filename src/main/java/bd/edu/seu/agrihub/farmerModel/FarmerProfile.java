package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private String location;
    private LocalDate birthDate;
    private String profileImage;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

}

