package bd.edu.seu.agrihub.farmerRepositories;

import bd.edu.seu.agrihub.farmerModel.Land;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface LandRepository extends JpaRepository<Land, Long> {
    List<Land> findByFarmer_Username(String username);
    long countByFarmer_Username(String username);;

}
