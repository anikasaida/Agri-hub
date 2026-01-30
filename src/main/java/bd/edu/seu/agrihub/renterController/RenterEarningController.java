package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import bd.edu.seu.agrihub.renterService.RenterEarningService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/renter/earnings")
public class RenterEarningController {

    private final RenterEarningService renterEarningService;
    private final UserRepository userRepo;

    public RenterEarningController(RenterEarningService renterEarningService, UserRepository userRepo) {
        this.renterEarningService = renterEarningService;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String page(Model model, Authentication auth){
        User renter = userRepo.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("list", renterEarningService.getAll(renter));
        model.addAttribute("today", renterEarningService.today(renter));
        model.addAttribute("month", renterEarningService.thisMonth(renter));
        model.addAttribute("total", renterEarningService.total(renter));

        return "renter-earning";
    }



    @PostMapping("/add")
    public String add(@RequestParam String farmer, String equip, int days, double amount, Authentication auth){
        User renter = userRepo.findByUsername(auth.getName()).orElseThrow();
        renterEarningService.addManual(renter, farmer, equip, days, amount);
        return "redirect:/renter/earnings";
    }
}
