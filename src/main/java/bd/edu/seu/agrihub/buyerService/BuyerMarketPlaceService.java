package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerRepositories.BuyersMarketPlaceRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerMarketPlaceService {

    private final BuyersMarketPlaceRepository buyersMarketPlaceRepository;
    public BuyerMarketPlaceService(BuyersMarketPlaceRepository buyersMarketPlaceRepository) {
        this.buyersMarketPlaceRepository =buyersMarketPlaceRepository;
    }



    public BuyerMarketPlace save(BuyerMarketPlace order){
        return buyersMarketPlaceRepository.save(order);
    }

    public List<BuyerMarketPlace> getByBuyer(User buyer){
        return buyersMarketPlaceRepository.findByBuyer(buyer);
    }

    public List<BuyerMarketPlace> getAcceptedUnpaidOrders(User buyer){
        return buyersMarketPlaceRepository.findByBuyerAndStatusAndPaid(buyer, "ACCEPTED", false);
    }
}
