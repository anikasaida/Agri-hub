package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerModel.FarmerProfile;
import bd.edu.seu.agrihub.farmerService.FarmerProfileService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/farmer")
public class FarmerProfileController {

    @Autowired
    private UserService userService;

    @Autowired
    private FarmerProfileService profileService;

    @GetMapping("/profile")
    public String profile(Model model, Authentication auth){
        User user = userService.findByUsername(auth.getName());
        FarmerProfile profile = profileService.getByUser(user);

        if(profile == null){
            profile = new FarmerProfile();
            profile.setUser(user);
            profileService.save(profile);
        }

        model.addAttribute("user", user);
        model.addAttribute("profile", profile);

        return "farmer-profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute FarmerProfile profile, Authentication auth){

        User user = userService.findByUsername(auth.getName());
        profile.setUser(user);
        profileService.save(profile);
        return "redirect:/farmer/profile";
    }


}


