package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerModel.Land;
import bd.edu.seu.agrihub.farmerService.LandService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/farmer/land")
public class FarmerLandController {

    private final LandService landService;
    private final UserService userService;

    public FarmerLandController(LandService landService, UserService userService) {
        this.landService = landService;
        this.userService = userService;
    }

    @GetMapping
    public String landPage(Model model){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        model.addAttribute("lands", landService.getMyLands(username));
        return "farmer-land";
    }




    @PostMapping("/save")
    public String saveLand(@ModelAttribute Land land){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User farmer = userService.findByUsername(username);
        landService.save(land, farmer);

        return "redirect:/farmer/land";
    }




    @GetMapping("/delete/{id}")
    public String deleteLand(@PathVariable Long id){
        landService.delete(id);
        return "redirect:/farmer/land";
    }
}

