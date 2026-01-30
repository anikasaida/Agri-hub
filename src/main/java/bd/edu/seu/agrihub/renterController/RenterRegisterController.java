package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RenterRegisterController {

    @Autowired
    private UserService userService;

    @PostMapping("/register-renter")
    public String registerRenter(@RequestParam String fullName, @RequestParam String username, @RequestParam String password){
        User user = new User();
        user.setFullName(fullName);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("RENTER");

        userService.save(user);

        return "redirect:/login?role=RENTER";
    }
}

