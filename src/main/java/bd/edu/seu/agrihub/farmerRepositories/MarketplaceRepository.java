package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarketplaceRepository extends JpaRepository<MarketplaceListing, Long> {
    List<MarketplaceListing> findByFarmerId(Long farmerId);
    long countByFarmer_Username(String username);
    List<MarketplaceListing> findTop6ByOrderByIdDesc();

}

