package bd.edu.seu.agrihub.renterModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RenterEquipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(length = 1000)
    private String description;
    private double pricePerDay;
    private String image;
    private boolean available = true;

    @ManyToOne
    private User renter;
}
