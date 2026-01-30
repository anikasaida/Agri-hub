package bd.edu.seu.agrihub.adminService;

import bd.edu.seu.agrihub.adminRepositories.AdminUserRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserService {

    private final AdminUserRepository adminUserRepository;

    public AdminUserService(AdminUserRepository userRepo) {
        this.adminUserRepository = userRepo;
    }

    public List<User> getAllUsers() {
        return adminUserRepository.findAll();
    }

    public void blockUser(Long id) {
        User user = adminUserRepository.findById(id).orElseThrow();
        user.setEnabled(false);
        adminUserRepository.save(user);
    }

    public void unblockUser(Long id) {
        User user = adminUserRepository.findById(id).orElseThrow();
        user.setEnabled(true);
        adminUserRepository.save(user);
    }
}
