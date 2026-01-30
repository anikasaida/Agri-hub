package bd.edu.seu.agrihub.buyerRepositories;

import bd.edu.seu.agrihub.buyerModel.BuyerComplaint;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyerComplaintRepository extends JpaRepository<BuyerComplaint, Long> {

    List<BuyerComplaint> findByBuyer(User buyer);

    List<BuyerComplaint> findByStatus(String status);
}