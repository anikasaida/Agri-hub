package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.FavoriteFarmer;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteFarmerRepository extends JpaRepository<FavoriteFarmer, Long> {

    long countByBuyer(User buyer);
    List<FavoriteFarmer> findByBuyer(User buyer);
    boolean existsByBuyerAndFarmerId(User buyer, Long farmerId);

}
