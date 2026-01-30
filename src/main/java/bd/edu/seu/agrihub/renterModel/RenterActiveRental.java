package bd.edu.seu.agrihub.renterModel;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "renter_active_rentals")
public class RenterActiveRental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User farmer;

    @ManyToOne
    private User renter;

    @ManyToOne
    private RenterEquipment equipment;
    private int days;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean completed = false;


}
