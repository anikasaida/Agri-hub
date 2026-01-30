package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "marketplace_listings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarketplaceListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;
    private String description;
    private double pricePerKg;
    private int quantity;
    private String location;
    private Double offerPrice;
    private String farmerName;
    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "farmer_id", nullable = false)
    private User farmer;

    @OneToMany(mappedBy = "listing")
    private List<BuyerMarketPlace> orders;

    
}
