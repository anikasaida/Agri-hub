package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerService.BuyerMarketPlaceService;
import bd.edu.seu.agrihub.buyerService.BuyerOrderService;
import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.farmerService.FarmerNotificationService;
import bd.edu.seu.agrihub.farmerService.MarketplaceService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/buyer/marketplace")
public class BuyerMarketPlaceController {

    private final FarmerNotificationService farmerNotificationService;
    private final MarketplaceService marketplaceService;
    private final BuyerMarketPlaceService buyerMarketPlaceService;
    private final UserService userService;
    private BuyerOrderService buyerOrderService;

    public BuyerMarketPlaceController(MarketplaceService marketplaceService, BuyerMarketPlaceService buyerMarketPlaceService, FarmerNotificationService farmerNotificationService, UserService userService,BuyerOrderService buyerOrderService) {
        this.marketplaceService = marketplaceService;
        this.buyerMarketPlaceService = buyerMarketPlaceService;
        this.farmerNotificationService = farmerNotificationService;
        this.userService = userService;
        this.buyerOrderService= buyerOrderService;
    }



    @GetMapping
    public String page(@RequestParam(required = false) Boolean all, Model model, Authentication authentication){

        if(all != null && all){
            model.addAttribute("listings", marketplaceService.getAll());
            model.addAttribute("showAll", true);
        }else{
            model.addAttribute("listings", marketplaceService.getRandom(3));
            model.addAttribute("showAll", false);
        }

        User buyer = userService.findByUsername(authentication.getName());
        model.addAttribute("orders", buyerMarketPlaceService.getByBuyer(buyer));

        return "buyer-marketplace";
    }


    @PostMapping("/order")
    public String order(@RequestParam Long listingId, int quantity, String buyerLocation, Authentication authentication, RedirectAttributes redirectAttributes){
        MarketplaceListing listing = marketplaceService.getById(listingId);

        if(listing == null){
            redirectAttributes.addFlashAttribute("error", "Product not found");
            return "redirect:/buyer/marketplace";
        }

        if(quantity > listing.getQuantity()){
            redirectAttributes.addFlashAttribute("error", "Not enough stock");
            return "redirect:/buyer/marketplace";
        }


        User buyer = userService.findByUsername(authentication.getName());
        BuyerMarketPlace order = new BuyerMarketPlace();
        order.setListing(listing);
        order.setBuyer(buyer);
        order.setQuantity(quantity);
        order.setTotalPrice(listing.getPricePerKg() * quantity);
        order.setStatus("PENDING");
        order.setBuyerLocation(buyerLocation);
        buyerMarketPlaceService.save(order);
        buyerOrderService.createOrder(buyer, listing, quantity, buyerLocation);
        listing.setQuantity(listing.getQuantity() - quantity);
        marketplaceService.save(listing);
        farmerNotificationService.createOrderNotification(order);
        redirectAttributes.addFlashAttribute("success", "Order placed successfully!");
        return "redirect:/buyer/marketplace";
    }

}
