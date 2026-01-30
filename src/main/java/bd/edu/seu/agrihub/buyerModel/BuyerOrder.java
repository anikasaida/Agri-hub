package bd.edu.seu.agrihub.buyerModel;

import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "buyer_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private MarketplaceListing listing;

    @ManyToOne
    private User buyer;

    @ManyToOne
    private User farmer;
    private int quantity;
    private double pricePerKg;
    private double totalAmount;
    private String status;
    private boolean paid = false;
    private String buyerLocation;
    private LocalDateTime orderTime = LocalDateTime.now();
}
