package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import bd.edu.seu.agrihub.renterService.RenterDashboardService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/renter")
public class RenterDashboardController {

    private final UserRepository userRepository;
    private final RenterDashboardService renterDashboardService;

    public RenterDashboardController(UserRepository userRepository, RenterDashboardService renterDashboardService) {
        this.userRepository = userRepository;
        this.renterDashboardService = renterDashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User renter = userRepository.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("username", renter.getUsername());
        model.addAttribute("initial", renter.getUsername().substring(0,1).toUpperCase());
        model.addAttribute("totalEquipment", renterDashboardService.totalEquipment(renter));
        model.addAttribute("monthEarning", renterDashboardService.thisMonthEarning(renter));
        model.addAttribute("pendingBookings", renterDashboardService.pendingBookings(renter));
        model.addAttribute("activeRentals", renterDashboardService.activeRentals(renter));

        return "renter-dashboard";
    }

}
