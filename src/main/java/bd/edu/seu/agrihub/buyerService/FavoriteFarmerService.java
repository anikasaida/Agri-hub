package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.FavoriteFarmer;
import bd.edu.seu.agrihub.buyerRepositories.FavoriteFarmerRepository;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class FavoriteFarmerService {

    private final FavoriteFarmerRepository favoriteFarmerRepository;
    private final UserRepository userRepository;

    public FavoriteFarmerService(FavoriteFarmerRepository favoriteFarmerRepository, UserRepository userRepository) {
        this.favoriteFarmerRepository =favoriteFarmerRepository;
        this.userRepository = userRepository;
    }

    public void addFavorite(User buyer, Long farmerId) {
        if(favoriteFarmerRepository.existsByBuyerAndFarmerId(buyer, farmerId)) return;

        User farmer = userRepository.findById(farmerId).orElseThrow();
        FavoriteFarmer fav = new FavoriteFarmer();
        fav.setBuyer(buyer);
        fav.setFarmer(farmer);
        favoriteFarmerRepository.save(fav);
    }

    public void removeFavorite(Long id) {
        favoriteFarmerRepository.deleteById(id);
    }
}
