package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerService.BuyerDashboardService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/buyer")
public class BuyerDashboardController {

    private final BuyerDashboardService buyerDashboardService;
    private final UserService userService;
    public BuyerDashboardController(BuyerDashboardService buyerDashboardService, UserService userService) {
        this.buyerDashboardService = buyerDashboardService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {

        User buyer = userService.findByUsername(auth.getName());
        model.addAttribute("username", buyer.getUsername());
        model.addAttribute("stats", buyerDashboardService.getStats(buyer));
        model.addAttribute("recentProducts", buyerDashboardService.getRecentProducts());
        model.addAttribute("favoriteFarmers", buyerDashboardService.getFavoriteFarmers(buyer));

        return "buyer-dashboard";
    }
}


