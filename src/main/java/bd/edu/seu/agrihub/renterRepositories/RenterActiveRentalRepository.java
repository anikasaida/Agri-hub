package bd.edu.seu.agrihub.renterRepositories;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterActiveRental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface RenterActiveRentalRepository extends JpaRepository<RenterActiveRental, Long> {

    List<RenterActiveRental> findByRenterAndCompletedFalse(User renter);
}
