package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerModel.BuyerOrder;
import bd.edu.seu.agrihub.buyerService.BuyerOrderService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/buyer/orders")
public class BuyerOrderController {

    private final BuyerOrderService buyerOrderService;
    private final UserService userService;

    public BuyerOrderController(BuyerOrderService buyerOrderService, UserService userService) {
        this.buyerOrderService= buyerOrderService;
        this.userService = userService;
    }

    @GetMapping
    public String orders(Authentication auth, Model model){

        User buyer = userService.findByUsername(auth.getName());
        List<BuyerOrder> orders = buyerOrderService.getOrdersByBuyer(buyer);
        model.addAttribute("orders", orders);

        return "buyer-orders";
    }
}
