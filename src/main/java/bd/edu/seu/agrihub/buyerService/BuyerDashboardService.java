package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.BuyerDashboardStats;
import bd.edu.seu.agrihub.buyerModel.BuyerMarketPlace;
import bd.edu.seu.agrihub.buyerModel.FavoriteFarmer;
import bd.edu.seu.agrihub.buyerModel.Product;
import bd.edu.seu.agrihub.buyerRepositories.BuyersMarketPlaceRepository;
import bd.edu.seu.agrihub.buyerRepositories.FavoriteFarmerRepository;
import bd.edu.seu.agrihub.buyerRepositories.ProductRepository;
import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.farmerRepositories.MarketplaceRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerDashboardService {

    private final BuyersMarketPlaceRepository buyersMarketPlaceRepository;
    private final FavoriteFarmerRepository favoritefarmerRepository;
    private final ProductRepository productRepository;
    private final MarketplaceRepository marketplaceRepository;


    public BuyerDashboardService(BuyersMarketPlaceRepository buyersMarketPlaceRepository, FavoriteFarmerRepository favoritefarmerRepository, ProductRepository productRepository,MarketplaceRepository marketplaceRepository) {
        this.buyersMarketPlaceRepository = buyersMarketPlaceRepository;
        this.favoritefarmerRepository = favoritefarmerRepository;
        this.productRepository = productRepository;
        this.marketplaceRepository = marketplaceRepository;
    }

    public BuyerDashboardStats getStats(User buyer) {

        BuyerDashboardStats stats = new BuyerDashboardStats();
        stats.setActiveOrders(buyersMarketPlaceRepository.countByBuyerAndStatus(buyer, "PENDING")
                + buyersMarketPlaceRepository.countByBuyerAndStatus(buyer, "ACCEPTED"));
        stats.setDeliveredOrders(buyersMarketPlaceRepository.countByBuyerAndPaymentStatus(buyer, "PAID"));
        stats.setFavoriteFarmers(favoritefarmerRepository.countByBuyer(buyer));
        Double total = buyersMarketPlaceRepository.sumPaidAmountByBuyerAndPaymentStatus(buyer, "PAID");
        stats.setTotalSpent(total == null ? 0 : total);
        return stats;
    }



    public List<MarketplaceListing> getRecentProducts() {
        return marketplaceRepository.findTop6ByOrderByIdDesc();
    }


    public List<FavoriteFarmer> getFavoriteFarmers(User buyer) {
        return favoritefarmerRepository.findByBuyer(buyer);
    }


}



