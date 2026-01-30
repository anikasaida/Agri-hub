package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import bd.edu.seu.agrihub.renterService.RenterActiveRentalService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/renter/active-rentals")
public class RenterActiveRentalController {

    private final RenterActiveRentalService renterActiveRentalService;
    private final UserRepository userRepository;

    public RenterActiveRentalController(RenterActiveRentalService renterActiveRentalService, UserRepository userRepository) {
        this.renterActiveRentalService = renterActiveRentalService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String page(Model model, Authentication auth){
        User renter = userRepository.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("activeRentals", renterActiveRentalService.getActiveRentals(renter));
        model.addAttribute("today", LocalDate.now());

        return "renter-complain";
    }


    @PostMapping("/complete")
    public String complete(@RequestParam Long id){
        renterActiveRentalService.markReturned(id);
        return "redirect:/renter/active-rentals";
    }
}
