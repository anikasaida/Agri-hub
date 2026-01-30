package bd.edu.seu.agrihub.buyerService;


import bd.edu.seu.agrihub.buyerModel.BuyerOrder;
import bd.edu.seu.agrihub.buyerRepositories.BuyerOrderRepository;
import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerOrderService {
@Autowired

    private final BuyerOrderRepository buyerOrderRepository;
    public BuyerOrderService(BuyerOrderRepository buyerOrderRepository) {
        this.buyerOrderRepository= buyerOrderRepository;
    }



    public BuyerOrder createOrder(User buyer, MarketplaceListing listing, int qty, String location){

        BuyerOrder order = new BuyerOrder();
        order.setBuyer(buyer);
        order.setFarmer(listing.getFarmer());
        order.setListing(listing);
        order.setQuantity(qty);
        order.setPricePerKg(listing.getPricePerKg());
        order.setTotalAmount(qty * listing.getPricePerKg());
        order.setStatus("PENDING");
        order.setBuyerLocation(location);

        return buyerOrderRepository.save(order);
    }



    public List<BuyerOrder> getOrdersByBuyer(User buyer){
        return buyerOrderRepository.findByBuyerOrderByIdDesc(buyer);
    }




    public List<BuyerOrder> getAcceptedUnpaidOrders(User buyer){
        return buyerOrderRepository.findByBuyerAndStatusAndPaid(buyer, "ACCEPTED", false);
    }



    public void markOrdersPaid(List<Long> orderIds){

        for(Long id : orderIds){
            BuyerOrder order = buyerOrderRepository.findById(id).orElseThrow();
            order.setPaid(true);
            order.setStatus("PAID");
            buyerOrderRepository.save(order);
        }
    }

    public List<BuyerOrder> getOrdersForFarmer(User farmer){
        return buyerOrderRepository.findByFarmer(farmer);
    }

}
