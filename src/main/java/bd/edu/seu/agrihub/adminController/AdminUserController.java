package bd.edu.seu.agrihub.adminController;

import bd.edu.seu.agrihub.adminService.AdminUserService;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {
    private final AdminUserService adminUserService;
    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService =adminUserService;
    }

    @GetMapping
    public String usersPage(Model model) {
        List<User> users = adminUserService.getAllUsers();
        model.addAttribute("users", users);
        return "admin-users";
    }


    @PostMapping("/block")
    public String blockUser(@RequestParam Long id) {
        adminUserService.blockUser(id);
        return "redirect:/admin/users";
    }


    @PostMapping("/unblock")
    public String unblockUser(@RequestParam Long id) {
        adminUserService.unblockUser(id);
        return "redirect:/admin/users";
    }
}
