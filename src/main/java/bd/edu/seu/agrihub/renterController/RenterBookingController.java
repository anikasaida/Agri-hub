package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import bd.edu.seu.agrihub.renterService.RentalBookingService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/renter/bookings")
public class RenterBookingController {

    private final RentalBookingService rentalBookingService;
    private final UserRepository userRepository;
    public RenterBookingController(RentalBookingService rentalBookingService, UserRepository userRepository) {
        this.rentalBookingService = rentalBookingService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String page(Model model, Authentication auth) {
        User renter = userRepository.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("bookings", rentalBookingService.getRequestsForRenter(renter));
        return "renter-booking-details";
    }



    @PostMapping("/approve")
    public String approve(@RequestParam Long id) {
        rentalBookingService.approve(id);
        return "redirect:/renter/bookings";
    }



    @PostMapping("/reject")
    public String reject(@RequestParam Long id) {
        rentalBookingService.reject(id);
        return "redirect:/renter/bookings";
    }



    @PostMapping("/complete")
    public String complete(@RequestParam Long id) {
        rentalBookingService.complete(id);
        return "redirect:/renter/bookings";
    }
}
