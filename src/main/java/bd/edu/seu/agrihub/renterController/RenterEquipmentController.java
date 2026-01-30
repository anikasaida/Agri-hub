package bd.edu.seu.agrihub.renterController;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import bd.edu.seu.agrihub.renterService.RenterEquipmentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/renter/equipment")
public class RenterEquipmentController {

    private final RenterEquipmentService renterEquipmentService;
    private final UserService userService;
    public RenterEquipmentController(RenterEquipmentService renterEquipmentService, UserService userService) {
        this.renterEquipmentService = renterEquipmentService;
        this.userService = userService;
    }

    @GetMapping
    public String equipmentPage(Authentication auth, Model model){
        User renter = userService.findByUsername(auth.getName());
        model.addAttribute("renter", renter);
        model.addAttribute("equipments", renterEquipmentService.getByRenter(renter));
        return "renter-equipment";
    }


    @PostMapping("/save")
    public String saveEquipment(Authentication auth, @RequestParam String name, @RequestParam String description, @RequestParam double pricePerDay, @RequestParam MultipartFile imageFile) throws Exception {
        User renter = userService.findByUsername(auth.getName());
        renterEquipmentService.saveEquipment(renter, name, description, pricePerDay, imageFile);
        return "redirect:/renter/equipment";
    }



    @PostMapping("/delete")
    public String delete(Authentication auth, @RequestParam Long id){
        User renter = userService.findByUsername(auth.getName());
        renterEquipmentService.delete(id, renter);
        return "redirect:/renter/equipment";
    }


    @PostMapping("/update")
    public String update(Authentication auth, @RequestParam Long id, @RequestParam String name, @RequestParam String description, @RequestParam double pricePerDay, @RequestParam(required = false) MultipartFile imageFile) throws Exception {
        User renter = userService.findByUsername(auth.getName());
        renterEquipmentService.updateEquipment(id, renter, name, description, pricePerDay, imageFile);
        return "redirect:/renter/equipment";
    }
}
