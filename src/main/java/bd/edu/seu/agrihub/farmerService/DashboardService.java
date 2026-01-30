package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.UpcomingCropDTO;
import bd.edu.seu.agrihub.farmerModel.Crop;
import bd.edu.seu.agrihub.farmerRepositories.CropRepository;
import bd.edu.seu.agrihub.farmerRepositories.LandRepository;
import bd.edu.seu.agrihub.farmerRepositories.MarketplaceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class DashboardService {

    private final CropRepository cropRepository;
    private final LandRepository landRepository;
    private final MarketplaceRepository marketplaceRepository;

    public DashboardService(CropRepository cropRepository, LandRepository landRepository, MarketplaceRepository marketplaceRepository) {
        this.cropRepository = cropRepository;
        this.landRepository = landRepository;
        this.marketplaceRepository = marketplaceRepository;
    }



    public long getActiveCropCount(String username) {
        return cropRepository.countByFarmer_UsernameAndActiveTrue(username);
    }


    public long getLandCount(String username) {
        return landRepository.countByFarmer_Username(username);
    }


    public long getMarketplaceCount(String username) {
        return marketplaceRepository.countByFarmer_Username(username);
    }


    public List<UpcomingCropDTO> getUpcomingCrops(String username) {

        List<Crop> crops = cropRepository.findByFarmer_UsernameAndHarvestDateAfter(username, LocalDate.now());

        return crops.stream().limit(5)
                .map(c -> new UpcomingCropDTO(
                        c.getCropName(),
                        (int) ChronoUnit.DAYS.between(
                                LocalDate.now(), c.getHarvestDate()
                        )))
                .toList();
    }


    public String getAiSuggestion(String username) {
        long active = getActiveCropCount(username);
        long land = getLandCount(username);
        if (land == 0) return "Add land first";
        if (active == 0) return "Rice";
        if (active < 3) return "Vegetables";
        return "Crop rotation recommended";
    }

}

