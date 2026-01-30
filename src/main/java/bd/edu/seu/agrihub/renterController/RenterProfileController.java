package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import bd.edu.seu.agrihub.renterModel.RenterProfile;
import bd.edu.seu.agrihub.renterService.RenterProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/renter/profile")
public class RenterProfileController {

    private final UserService userService;
    private final RenterProfileService renterProfileService;

    public RenterProfileController(UserService userService, RenterProfileService renterProfileService) {
        this.userService = userService;
        this.renterProfileService = renterProfileService;
    }

    @GetMapping
    public String profilePage(Authentication auth, Model model) {
        User user = userService.findByUsername(auth.getName());
        RenterProfile profile = renterProfileService.getOrCreate(user);
        model.addAttribute("renter", user);
        model.addAttribute("profile", profile);
        return "renter-profile";
    }


    @PostMapping("/update")
    public String updateProfile(Authentication auth, @RequestParam String nickName, @RequestParam String gender, @RequestParam String country, @RequestParam String language, @RequestParam String timeZone, @RequestParam(required = false) MultipartFile imageFile) throws Exception {
        User user = userService.findByUsername(auth.getName());
        renterProfileService.updateProfile(user, nickName, gender, country, language, timeZone, imageFile);
        return "redirect:/renter/profile";
    }
}
