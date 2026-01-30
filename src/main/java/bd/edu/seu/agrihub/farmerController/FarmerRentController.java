package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerService.FarmerRentService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import bd.edu.seu.agrihub.renterService.RenterEquipmentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/farmer/rent")
public class FarmerRentController {

    private final RenterEquipmentService renterEquipmentService;
    private final FarmerRentService farmerRentService;
    private final UserRepository userRepository;

    public FarmerRentController(RenterEquipmentService renterEquipmentService, FarmerRentService farmerRentService, UserRepository userRepository) {
        this.renterEquipmentService = renterEquipmentService;
        this.farmerRentService = farmerRentService;
        this.userRepository = userRepository;
    }


    @GetMapping
    public String page(Model model, Authentication auth) {

        User farmer = userRepository.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("equipments", renterEquipmentService.getAvailableEquipments());
        model.addAttribute("history", farmerRentService.getHistory(farmer));

        return "farmer-rent";
    }


    @PostMapping("/book")
    public String book(@RequestParam Long equipmentId, @RequestParam String name, @RequestParam String phone, @RequestParam String location, @RequestParam String payment, @RequestParam int days, Authentication auth) {

        User farmer = userRepository.findByUsername(auth.getName()).orElseThrow();
        RenterEquipment equipment = renterEquipmentService.getById(equipmentId);
        farmerRentService.createBooking(farmer, equipment, name, phone, location, payment, days);

        return "redirect:/farmer/rent";
    }
}
