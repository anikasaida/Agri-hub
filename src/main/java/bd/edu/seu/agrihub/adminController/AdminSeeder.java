package bd.edu.seu.agrihub.adminController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @PostConstruct
    public void createAdmin() {

        User u = repo.findByUsername("admin").orElse(new User());

        u.setUsername("admin");
        u.setPassword(encoder.encode("AgriHub@Admin#2026"));
        u.setRole("ADMIN");
        u.setFullName("System Admin");
        u.setEnabled(true);

        repo.save(u);
    }

}
