package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerService.BuyerMarketPlaceService;
import bd.edu.seu.agrihub.buyerService.BuyerPaymentService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/buyer/payment")
public class BuyerPaymentController {

    private final BuyerMarketPlaceService buyerMarketPlaceService;
    private final UserService userService;
    private final BuyerPaymentService buyerPaymentService;

    public BuyerPaymentController(BuyerMarketPlaceService buyerMarketPlaceService, UserService userService, BuyerPaymentService buyerPaymentService) {
        this.buyerMarketPlaceService = buyerMarketPlaceService;
        this.userService = userService;
        this.buyerPaymentService = buyerPaymentService;
    }

    @GetMapping("")
    public String paymentPage(Model model, Authentication auth){
        User buyer = userService.findByUsername(auth.getName());
        List<BuyerMarketPlace> orders = buyerMarketPlaceService.getAcceptedUnpaidOrders(buyer);
        model.addAttribute("orders", orders);
        return "buyer-payment";
    }

    @PostMapping("/pay")
    public String pay(@RequestParam String orderIds, double totalAmount, double paidAmount, String paymentMethod, String address, String phone, @RequestParam(required = false) String note, Authentication auth){

        User buyer = userService.findByUsername(auth.getName());
        List<Long> ids = Arrays.stream(orderIds.split(",")).map(Long::parseLong).collect(Collectors.toList());
        buyerPaymentService.processPayment(buyer, ids, paidAmount, paymentMethod, address, phone, note);

        return "redirect:/buyer/orders";
    }
}
