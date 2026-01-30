package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerModel.BuyerOrder;
import bd.edu.seu.agrihub.buyerModel.BuyerPayment;
import bd.edu.seu.agrihub.buyerRepositories.BuyerOrderRepository;
import bd.edu.seu.agrihub.buyerRepositories.BuyerPaymentRepository;
import bd.edu.seu.agrihub.buyerRepositories.BuyersMarketPlaceRepository;
import bd.edu.seu.agrihub.farmerService.FarmerIncomeService;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerPaymentService {
    @Autowired
    private BuyerOrderRepository buyerOrderRepository;

    private final BuyerPaymentRepository buyerPaymentRepository;
    private final BuyersMarketPlaceRepository buyersMarketPlaceRepository;
    private final FarmerIncomeService farmerIncomeService;

    public BuyerPaymentService(BuyerPaymentRepository buyerPaymentRepository, BuyersMarketPlaceRepository buyersMarketPlaceRepository, FarmerIncomeService farmerIncomeService) {
        this.buyerPaymentRepository = buyerPaymentRepository;
        this.buyersMarketPlaceRepository = buyersMarketPlaceRepository;
        this.farmerIncomeService = farmerIncomeService;
    }



    public List<BuyerMarketPlace> getAcceptedUnpaidOrders(User buyer){
        return buyersMarketPlaceRepository.findByBuyerAndStatusAndPaidFalse(buyer, "ACCEPTED");
    }



    public void processPayment(User buyer, List<Long> orderIds, double paidAmount, String paymentMethod, String address, String phone, String note){
        List<BuyerMarketPlace> orders = buyersMarketPlaceRepository.findAllById(orderIds);

        if(orders.isEmpty()){
            throw new RuntimeException("No orders selected");
        }

        for(BuyerMarketPlace o : orders){
            if(!o.getBuyer().getId().equals(buyer.getId())){
                throw new RuntimeException("Unauthorized payment attempt");
            }
        }

        User farmer = orders.get(0).getListing().getFarmer();

        double total = orders.stream()
                .mapToDouble(BuyerMarketPlace::getTotalPrice)
                .sum();

        if(paidAmount < total){
            throw new RuntimeException("Full payment required");
        }

        BuyerPayment payment = new BuyerPayment();
        payment.setBuyer(buyer);
        payment.setFarmer(farmer);
        payment.setTotalAmount(total);
        payment.setPaidAmount(paidAmount);
        payment.setPaymentMethod(paymentMethod);
        payment.setAddress(address);
        payment.setPhone(phone);
        payment.setNote(note);

        buyerPaymentRepository.save(payment);

        for(BuyerMarketPlace o : orders){
            o.setPaid(true);
            o.setStatus("PAID");
            buyersMarketPlaceRepository.save(o);

            List<BuyerOrder> buyerOrders = buyerOrderRepository.findByBuyerAndListing(buyer, o.getListing());

            for (BuyerOrder order : buyerOrders) {
                order.setPaid(true);
                order.setStatus("PAID");
                buyerOrderRepository.save(order);
            }

            farmerIncomeService.addIncome(
                    o.getListing().getFarmer(),
                    o.getTotalPrice(),
                    "INCOME",
                    "Crop Sale - " + o.getListing().getCropName());

        }

    }
}
