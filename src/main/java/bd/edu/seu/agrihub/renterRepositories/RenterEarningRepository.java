package bd.edu.seu.agrihub.renterRepositories;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEarning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RenterEarningRepository extends JpaRepository<RenterEarning, Long> {

    List<RenterEarning> findByRenter(User renter);
    List<RenterEarning> findByRenterAndDateBetween(User renter, LocalDate start, LocalDate end);
}
