package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyersMarketPlaceRepository extends JpaRepository<BuyerMarketPlace,Long> {

    List<BuyerMarketPlace> findByBuyer(User buyer);

    long countByBuyerAndStatus(User buyer, String status);

    long countByBuyerAndPaymentStatus(User buyer, String paymentStatus);

    List<BuyerMarketPlace> findByBuyerAndStatusAndPaid(User buyer, String status, boolean paid);

    List<BuyerMarketPlace> findByBuyerAndStatusAndPaidFalse(User buyer, String status);

    @Query("""
    select coalesce(sum(b.paidAmount),0)
    from BuyerMarketPlace b
    where b.buyer = :buyer and b.paymentStatus = :status
""")
    Double sumPaidAmountByBuyerAndPaymentStatus(@Param("buyer") User buyer, @Param("status") String status);

}
