package bd.edu.seu.agrihub.renterRepositories;

import bd.edu.seu.agrihub.renterModel.RenterComplaint;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RenterComplaintRepository extends JpaRepository<RenterComplaint, Long> {

    List<RenterComplaint> findByRenter(User renter);

    List<RenterComplaint> findByStatus(String status);
}