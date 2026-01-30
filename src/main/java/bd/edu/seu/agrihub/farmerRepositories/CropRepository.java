package bd.edu.seu.agrihub.farmerRepositories;


import bd.edu.seu.agrihub.farmerModel.Crop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CropRepository extends JpaRepository<Crop, Long> {

    List<Crop> findByFarmer_Username(String username);

    List<Crop> findByFarmer_UsernameAndCropNameContainingIgnoreCase(String username, String cropName);
    long countByFarmer_UsernameAndActiveTrue(String username);

    List<Crop> findByFarmer_UsernameAndHarvestDateAfter(String username, LocalDate date);
}
