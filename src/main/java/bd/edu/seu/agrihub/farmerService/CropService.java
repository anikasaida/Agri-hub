package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.Crop;
import bd.edu.seu.agrihub.farmerModel.Land;
import bd.edu.seu.agrihub.farmerRepositories.CropRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CropService {

    private final CropRepository cropRepository;
    private final LandService landService;

    public CropService(CropRepository cropRepository, LandService landService) {
        this.cropRepository = cropRepository;
        this.landService = landService;
    }


    public List<Crop> getMyCrops(String username){
        return cropRepository.findByFarmer_Username(username);
    }


    public List<Crop> searchMyCrops(String username, String keyword){
        if(keyword == null || keyword.isBlank()){
            return getMyCrops(username);
        }
        return cropRepository.findByFarmer_UsernameAndCropNameContainingIgnoreCase(username, keyword);
    }



    public Crop save(Crop crop){
        Land land = crop.getLand();
        landService.markBooked(land);
        return cropRepository.save(crop);
    }

    public LocalDate calculateHarvestDate(String cropName, LocalDate plantDate) {

        int days;

        switch (cropName.toLowerCase()) {
            // 🌾 Cereals
            case "rice" -> days = 120;
            case "wheat" -> days = 110;
            case "corn" -> days = 100;

            // 🥔 Root Vegetables
            case "potato" -> days = 90;
            case "sweet potato" -> days = 110;
            case "carrot" -> days = 75;
            case "radish" -> days = 45;
            case "beetroot" -> days = 70;
            case "turnip" -> days = 60;
            case "ginger" -> days = 240;
            case "turmeric" -> days = 270;

            // 🥬 Leafy Vegetables
            case "spinach" -> days = 30;
            case "red amaranth" -> days = 25;
            case "mustard greens" -> days = 40;
            case "coriander" -> days = 30;
            case "lettuce" -> days = 45;
            case "kangkong" -> days = 35;
            case "fenugreek" -> days = 35;

            // 🍆 Fruit Vegetables
            case "brinjal" -> days = 100;
            case "eggplant" -> days = 100;
            case "tomato" -> days = 90;
            case "chili" -> days = 80;
            case "capsicum" -> days = 90;
            case "okra" -> days = 55;
            case "cucumber" -> days = 55;
            case "bottle gourd" -> days = 90;
            case "ridge gourd" -> days = 75;
            case "snake gourd" -> days = 80;
            case "bitter gourd" -> days = 70;
            case "pumpkin" -> days = 110;
            case "ash gourd" -> days = 120;
            case "zucchini" -> days = 60;

            // 🧅 Bulbs
            case "onion" -> days = 120;
            case "garlic" -> days = 150;
            case "leek" -> days = 120;

            // 🌱 Legumes
            case "lentil" -> days = 100;
            case "chickpea" -> days = 110;
            case "mung bean" -> days = 70;
            case "black gram" -> days = 75;
            case "soybean" -> days = 100;
            case "pea" -> days = 65;
            case "yard long bean" -> days = 75;

            // 🍉 Fruits
            case "banana" -> days = 300;
            case "mango" -> days = 150;
            case "jackfruit" -> days = 180;
            case "papaya" -> days = 210;
            case "pineapple" -> days = 450;
            case "watermelon" -> days = 90;
            case "melon" -> days = 85;
            case "guava" -> days = 120;
            case "orange" -> days = 180;
            case "lemon" -> days = 150;
            case "lime" -> days = 150;
            case "pomegranate" -> days = 200;
            case "lychee" -> days = 160;
            case "coconut" -> days = 365;

            // 🌶 Spices
            case "coriander seed" -> days = 90;
            case "mustard seed" -> days = 95;
            case "cumin" -> days = 110;
            case "fennel" -> days = 120;

            // 🌾 Others
            case "sugarcane" -> days = 365;
            case "jute" -> days = 120;
            case "sesame" -> days = 90;

            // 🔧 Default
            default -> days = 95;
        }

        return plantDate.plusDays(days);
    }
    public void delete(Long id){
        cropRepository.deleteById(id);
    }



    public String calculateStatus(LocalDate harvestDate) {
        LocalDate today = LocalDate.now();
        if (today.isAfter(harvestDate) || today.isEqual(harvestDate)) {
            return "READY";
        }
        return "GROWING";
    }
}
