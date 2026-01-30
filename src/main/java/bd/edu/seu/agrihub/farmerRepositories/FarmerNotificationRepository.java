package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.FarmerNotification;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerNotificationRepository extends JpaRepository<FarmerNotification, Long> {

    List<FarmerNotification> findByFarmerOrderByCreatedAtDesc(User farmer);
}
