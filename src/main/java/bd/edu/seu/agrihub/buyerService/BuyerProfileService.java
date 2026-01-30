package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerModel.BuyerProfile;
import bd.edu.seu.agrihub.buyerRepositories.BuyerProfileRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerProfileService {

    private final BuyerProfileRepository buyerProfileRepository;

    public BuyerProfileService(BuyerProfileRepository buyerProfileRepository) {
        this.buyerProfileRepository = buyerProfileRepository;
    }


    public BuyerProfile getByUser(User user){
        return buyerProfileRepository.findByUser(user);
    }

    public BuyerProfile save(BuyerProfile p){
        return buyerProfileRepository.save(p);
    }
}

