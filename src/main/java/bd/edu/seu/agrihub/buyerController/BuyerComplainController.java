package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerService.BuyerComplaintService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buyer/complain")
public class BuyerComplainController {

    @Autowired
    private BuyerComplaintService complaintService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String complainPage(Model model) {

        User buyer = userService.getCurrentUser();
        model.addAttribute("username", buyer.getUsername());
        model.addAttribute("complaints", complaintService.getComplaintsByBuyer(buyer));

        return "buyer-complaints";
    }

    @PostMapping
    public String submit(@RequestParam String title, @RequestParam String type, @RequestParam(required = false) String againstUser, @RequestParam(required = false) String reference, @RequestParam String description) {
        User buyer = userService.getCurrentUser();
        complaintService.submitComplaint(title, type, againstUser, reference, description, buyer);
        return "redirect:/buyer/complain";
    }



    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        complaintService.deleteComplaint(id);
        return "redirect:/buyer/complain";
    }
}
