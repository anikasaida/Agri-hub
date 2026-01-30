package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.farmerRepositories.MarketplaceRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MarketplaceService {

    private final MarketplaceRepository marketplaceRepository;

    public MarketplaceService(MarketplaceRepository marketplaceRepository) {
        this.marketplaceRepository = marketplaceRepository;
    }

    public MarketplaceListing save(MarketplaceListing listing){
        return marketplaceRepository.save(listing);
    }

    public List<MarketplaceListing> getAll(){
        return marketplaceRepository.findAll();
    }
    public List<MarketplaceListing> getAllListings(){
        return marketplaceRepository.findAll();
    }

    public MarketplaceListing getById(Long id){
        return marketplaceRepository.findById(id).orElseThrow();
    }

    public void delete(Long id){
        marketplaceRepository.deleteById(id);
    }

    public List<MarketplaceListing> getRandom(int limit){
        List<MarketplaceListing> all = marketplaceRepository.findAll();
        Collections.shuffle(all);
        return all.stream().limit(limit).toList();
    }

    public List<MarketplaceListing> getByFarmer(Long farmerId){
        return marketplaceRepository.findByFarmerId(farmerId);
    }
}




