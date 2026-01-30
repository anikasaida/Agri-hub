package bd.edu.seu.agrihub.buyerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyerPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User buyer;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private BuyerMarketPlace order;
    @ManyToOne
    private User farmer;

    private double totalAmount;
    private double paidAmount;
    private String paymentMethod;
    private String address;
    private String phone;
    private String note;
    private LocalDateTime paidAt = LocalDateTime.now();
}
