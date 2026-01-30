package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerService.DashboardService;
import bd.edu.seu.agrihub.farmerService.WeatherService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/farmer")
public class FarmerDashboardController {
    @Autowired
    private WeatherService weatherService;


    private final DashboardService dashboardService;
    private final UserService userService;
    public FarmerDashboardController(DashboardService dashboardService, UserService userService) {
        this.dashboardService = dashboardService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {

        String loginUsername = auth.getName();
        User user = userService.findByUsername(loginUsername);

        String fullName = user.getFullName();
        model.addAttribute("username", fullName);
        model.addAttribute("userInitial", (fullName != null && !fullName.isBlank()) ? fullName.substring(0,1).toUpperCase() : "F");

        model.addAttribute("activeCropCount", dashboardService.getActiveCropCount(loginUsername));
        model.addAttribute("landCount", dashboardService.getLandCount(loginUsername));
        model.addAttribute("marketplaceCount", dashboardService.getMarketplaceCount(loginUsername));
        model.addAttribute("upcomingCrops", dashboardService.getUpcomingCrops(loginUsername));
        model.addAttribute("aiSuggestion", dashboardService.getAiSuggestion(loginUsername));
        model.addAttribute("weather", weatherService.getTodayWeather());


        return "farmer-dashboard";
    }

}



