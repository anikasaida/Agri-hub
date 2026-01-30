package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.FarmerRent;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerRentRepository extends JpaRepository<FarmerRent, Long> {

    List<FarmerRent> findByFarmer(User farmer);

    List<FarmerRent> findByRenter(User renter);

    List<FarmerRent> findByStatus(FarmerRent.Status status);

    List<FarmerRent> findByRenterAndStatus(User renter, FarmerRent.Status status);

}
