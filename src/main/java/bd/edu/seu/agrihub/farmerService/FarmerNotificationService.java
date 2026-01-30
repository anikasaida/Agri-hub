package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.farmerModel.FarmerNotification;
import bd.edu.seu.agrihub.farmerRepositories.FarmerNotificationRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FarmerNotificationService {

    private final FarmerNotificationRepository farmerNotificationRepository;
    public FarmerNotificationService(FarmerNotificationRepository farmerNotificationRepository) {
        this.farmerNotificationRepository = farmerNotificationRepository;
    }

    public FarmerNotification getById(Long id) {
        return farmerNotificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
    }

    public void markAsRead(Long id) {
        FarmerNotification n = getById(id);
        n.setReadStatus(true);
        farmerNotificationRepository.save(n);
    }

    public List<FarmerNotification> getFarmerNotifications(User farmer) {
        return farmerNotificationRepository.findByFarmerOrderByCreatedAtDesc(farmer);
    }


    public void createOrderNotification(BuyerMarketPlace order) {

        FarmerNotification n = new FarmerNotification();
        n.setOrder(order);
        n.setFarmer(order.getListing().getFarmer());
        n.setType("ORDER");
        n.setMessage("New order: " + order.getQuantity() + "kg " + order.getListing().getCropName()
                + " | Location: " + order.getBuyerLocation());
        farmerNotificationRepository.save(n);
    }
}
