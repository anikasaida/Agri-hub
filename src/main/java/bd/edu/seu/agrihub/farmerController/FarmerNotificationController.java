package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerRepositories.BuyersMarketPlaceRepository;
import bd.edu.seu.agrihub.farmerModel.FarmerNotification;
import bd.edu.seu.agrihub.farmerService.FarmerNotificationService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/farmer")
public class FarmerNotificationController {

    private final FarmerNotificationService farmerNotificationService;
    private final BuyersMarketPlaceRepository buyersMarketPlaceRepository;
    private final UserService userService;

    public FarmerNotificationController(FarmerNotificationService farmerNotificationService, BuyersMarketPlaceRepository buyersMarketPlaceRepository, UserService userService) {
        this.farmerNotificationService = farmerNotificationService;
        this.buyersMarketPlaceRepository = buyersMarketPlaceRepository;
        this.userService = userService;
    }


    @GetMapping("/notifications")
    public String notifications(Model model, Authentication auth) {

        User farmer = userService.findByUsername(auth.getName());
        model.addAttribute("notifications", farmerNotificationService.getFarmerNotifications(farmer));

        return "farmer-notifications";
    }

    @PostMapping("/notifications/{id}/read")
    public String markRead(@PathVariable Long id) {
        farmerNotificationService.markAsRead(id);
        return "redirect:/farmer/notifications";
    }



    @PostMapping("/notifications/{id}/accept")
    public String acceptOrder(@PathVariable Long id) {

        FarmerNotification n = farmerNotificationService.getById(id);
        BuyerMarketPlace order = n.getOrder();
        order.setStatus("ACCEPTED");
        buyersMarketPlaceRepository.save(order);
        farmerNotificationService.markAsRead(id);
        return "redirect:/farmer/notifications";
    }


    @PostMapping("/notifications/{id}/reject")
    public String rejectOrder(@PathVariable Long id) {

        FarmerNotification n = farmerNotificationService.getById(id);
        BuyerMarketPlace order = n.getOrder();
        order.setStatus("REJECTED");
        buyersMarketPlaceRepository.save(order);

        farmerNotificationService.markAsRead(id);
        return "redirect:/farmer/notifications";
    }
}
