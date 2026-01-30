package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.FarmerProfile;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmerProfileRepository extends JpaRepository<FarmerProfile, Long> {
    FarmerProfile findByUser(User user);
}

