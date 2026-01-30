package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BuyerRegistrationController {

    @Autowired
   private UserService userService;

    @PostMapping("/register/buyer")
    public String register(User user){

        user.setRole("BUYER");
        userService.save(user);

        return "redirect:/login?role=BUYER";
    }
}
