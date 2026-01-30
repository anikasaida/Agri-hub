package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import bd.edu.seu.agrihub.renterService.RenterComplaintService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/renter/complain")
public class RenterComplaintController {

    private final RenterComplaintService renterComplaintService;
    private final UserService userService;

    public RenterComplaintController(RenterComplaintService renterComplaintService, UserService userService) {
        this.renterComplaintService = renterComplaintService;
        this.userService = userService;
    }



    @GetMapping
    public String page(Model model, Authentication auth) {

        User renter = userService.findByUsername(auth.getName());
        model.addAttribute("username", renter.getUsername());
        model.addAttribute("complaints", renterComplaintService.getComplaintsByRenter(renter));
        return "renter-complain";
    }



    @PostMapping
    public String submit(@RequestParam String title, @RequestParam String type, @RequestParam String againstUser, @RequestParam(required = false) String reference, @RequestParam String description, Authentication auth) {
        User renter = userService.findByUsername(auth.getName());
        renterComplaintService.submitComplaint(title, type, againstUser, reference, description, renter);
        return "redirect:/renter/complain";
    }



    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        renterComplaintService.deleteComplaint(id);
        return "redirect:/renter/complain";
    }
}