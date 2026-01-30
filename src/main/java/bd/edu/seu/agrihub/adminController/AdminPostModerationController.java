package bd.edu.seu.agrihub.adminController;

import bd.edu.seu.agrihub.adminService.MarketplacePostService;
import bd.edu.seu.agrihub.renterService.RenterEquipmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminPostModerationController {

    @GetMapping("/marketplace")
    public String marketplaceComingSoon() {
        return "admin-marketplace-monitor";
    }
}
