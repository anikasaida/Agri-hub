package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private BuyerMarketPlace order;

    @ManyToOne
    private User farmer;
    private String message;
    private boolean readStatus = false;
    private String type;
    private LocalDateTime createdAt = LocalDateTime.now();
}
