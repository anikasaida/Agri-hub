package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerService.FavoriteFarmerService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buyer/favorites")
public class BuyerFavoriteController {

    private final FavoriteFarmerService favoriteFarmerService;
    private final UserService userService;
    public BuyerFavoriteController(FavoriteFarmerService favoriteFarmerService, UserService userService) {
        this.favoriteFarmerService = favoriteFarmerService;
        this.userService = userService;
    }


    @PostMapping("/add/{farmerId}")
    public String add(@PathVariable Long farmerId, Authentication auth) {
        User buyer = userService.findByUsername(auth.getName());
        favoriteFarmerService.addFavorite(buyer, farmerId);

        return "redirect:/buyer/dashboard";
    }



    @PostMapping("/remove/{id}")
    public String remove(@PathVariable Long id) {
        favoriteFarmerService.removeFavorite(id);
        return "redirect:/buyer/dashboard";
    }
}
