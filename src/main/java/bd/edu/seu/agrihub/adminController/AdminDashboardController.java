package bd.edu.seu.agrihub.adminController;

import bd.edu.seu.agrihub.adminService.AdminDashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalUsers", adminDashboardService.totalUsers());
        model.addAttribute("totalFarmers", adminDashboardService.totalFarmers());
        model.addAttribute("totalBuyers",adminDashboardService.totalBuyers());
        model.addAttribute("totalRenters", adminDashboardService.totalRenters());
        model.addAttribute("complaints", adminDashboardService.recentPendingComplaints());

        return "admin-dashboard";
    }
}

