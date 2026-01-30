package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerDto.CropDto;
import bd.edu.seu.agrihub.farmerModel.Crop;
import bd.edu.seu.agrihub.farmerModel.Land;
import bd.edu.seu.agrihub.farmerService.CropService;
import bd.edu.seu.agrihub.farmerService.LandService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
@RequestMapping("/farmer/crops")
public class FarmerCropsController {

    @Autowired
    private CropService cropService;
    @Autowired
    private LandService landService;
    @Autowired
    private UserService userService;

    @GetMapping("")
    public String cropsPage(Model model, @RequestParam(value = "search", required = false) String search) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        List<Crop> crops = cropService.searchMyCrops(username, search);
        model.addAttribute("crops", crops);
        model.addAttribute("lands", landService.getMyLands(username));
        model.addAttribute("search", search == null ? "" : search);

        return "farmer-my-crops";
    }

    @PostMapping("/save")
    public String saveCrop(@ModelAttribute CropDto dto){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User farmer = userService.findByUsername(username);
        Land land = landService.getById(dto.landId());

        Crop crop = new Crop();
        crop.setCropName(dto.cropName());
        crop.setPlantDate(dto.plantDate());
        crop.setLand(land);
        crop.setFarmer(farmer);
        crop.setHarvestDate(cropService.calculateHarvestDate(dto.cropName(), dto.plantDate()));
        crop.setStatus(cropService.calculateStatus(crop.getHarvestDate()));
        crop.setActive(true);

        cropService.save(crop);
        return "redirect:/farmer/crops";
    }
}

