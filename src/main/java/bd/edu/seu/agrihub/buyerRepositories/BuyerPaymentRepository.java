package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.BuyerPayment;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BuyerPaymentRepository extends JpaRepository<BuyerPayment, Long> {

    List<BuyerPayment> findByBuyer(User buyer);

}
