package bd.edu.seu.agrihub.renterRepositories;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RenterEquipmentRepository extends JpaRepository<RenterEquipment, Long> {

    List<RenterEquipment> findByRenter(User renter);
    List<RenterEquipment> findByAvailableTrue();

}
