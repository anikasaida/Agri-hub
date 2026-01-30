package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FarmerRegistrationController {

    @Autowired
    private UserService userService;

    @PostMapping("/register/farmer")
    public String registerFarmer(@ModelAttribute User user){
        user.setRole("FARMER");
        userService.save(user);
        return "redirect:/login?role=FARMER";
    }
}

