package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "crops")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Crop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cropName;
    private LocalDate plantDate;
    private LocalDate harvestDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "land_id")
    private Land land;
    private boolean active;

    @ManyToOne
    private User farmer;
}
