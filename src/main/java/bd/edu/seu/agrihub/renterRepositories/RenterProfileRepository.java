package bd.edu.seu.agrihub.renterRepositories;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RenterProfileRepository extends JpaRepository<RenterProfile, Long> {

    Optional<RenterProfile> findByUser(User user);
}