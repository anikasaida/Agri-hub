package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.BuyerOrder;
import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BuyerOrderRepository extends JpaRepository<BuyerOrder, Long> {

    List<BuyerOrder> findByBuyer(User buyer);

    List<BuyerOrder> findByBuyerOrderByIdDesc(User buyer);

    List<BuyerOrder> findByBuyerAndStatus(User buyer, String status);

    List<BuyerOrder> findByBuyerAndStatusAndPaid(User buyer, String status, boolean paid);

    List<BuyerOrder> findByFarmer(User farmer);

    List<BuyerOrder> findByBuyerAndListing(User buyer, MarketplaceListing listing);
}
