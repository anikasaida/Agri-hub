package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Data
@Table(name = "farmer_income")
public class FarmerIncome {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User farmer;
    private double amount;
    private String type;
    private String title;
    private LocalDateTime createdAt = LocalDateTime.now();
}

