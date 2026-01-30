package bd.edu.seu.agrihub.adminRepositories;

import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminUserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(String role);
}
