package bd.edu.seu.agrihub.landingPage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class AuthPageController {

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String role) {

        if ("FARMER".equals(role)) return "login-farmer";
        if ("BUYER".equals(role)) return "login-buyer";
        if ("ADMIN".equals(role)) return "login-admin";
        if ("RENTER".equals(role)) return "login-renter";

        return "landing";
    }

    @GetMapping("/register")
    public String register(@RequestParam(required = false) String role) {

        if ("FARMER".equals(role)) return "register-farmer";
        if ("BUYER".equals(role)) return "register-buyer";
        if ("RENTER".equals(role)) return "register-renter";

        return "landing";
    }



//    @GetMapping("/forgot-password")
//    public String forgotPassword() {
//        return "forgot-password-renter";
//    }
//
//    @PostMapping("/forgot-password")
//    public String processForgotPassword(@RequestParam String email) {
//        return "redirect:/reset-password";
//    }
//
//    @GetMapping("/reset-password")
//    public String resetPassword() {
//        return "forgot-password-renter";
//    }
//
//    @PostMapping("/reset-password")
//    public String processResetPassword(
//            @RequestParam String password,
//            @RequestParam String confirmPassword
//    ) {
//
//        if (!password.equals(confirmPassword)) {
//            return "redirect:/reset-password?error";
//        }
//
//        return "redirect:/login?resetSuccess";
//    }
}


