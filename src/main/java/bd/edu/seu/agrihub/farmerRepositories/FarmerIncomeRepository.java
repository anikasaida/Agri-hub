package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.FarmerIncome;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FarmerIncomeRepository extends JpaRepository<FarmerIncome, Long> {
    List<FarmerIncome> findByFarmer(User farmer);

    List<FarmerIncome> findByFarmerOrderByCreatedAtDesc(User farmer);

}

