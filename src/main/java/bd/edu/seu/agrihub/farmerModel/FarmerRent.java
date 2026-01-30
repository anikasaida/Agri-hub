package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class FarmerRent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private RenterEquipment equipment;
    @ManyToOne
    private User farmer;

    @ManyToOne
    private User renter;
    private String farmerName;
    private String phone;
    private String location;
    private String paymentMethod;
    private int days;
    private double totalAmount;
    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        PENDING,
        APPROVED,
        REJECTED,
        COMPLETED
    }
}
