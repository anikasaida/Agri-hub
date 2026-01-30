package bd.edu.seu.agrihub.buyerModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BuyerDashboardStats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long activeOrders;
    private long deliveredOrders;
    private long favoriteFarmers;
    private double totalSpent;
}
