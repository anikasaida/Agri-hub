package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.BuyerProfile;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface BuyerProfileRepository extends JpaRepository<BuyerProfile, Long> {
    BuyerProfile findByUser(User user);
}
