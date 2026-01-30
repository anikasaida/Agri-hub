package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerModel.MarketplaceListing;
import bd.edu.seu.agrihub.farmerService.MarketplaceService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/farmer/marketplace")
public class FarmerMarketplaceController {

    private final MarketplaceService marketplaceService;
    private final UserService userService;
    public FarmerMarketplaceController(MarketplaceService marketplaceService, UserService userService) {
        this.marketplaceService = marketplaceService;
        this.userService = userService;
    }

    @GetMapping
    public String page(Model model, Authentication authentication){
        User farmer = userService.findByUsername(authentication.getName());
        model.addAttribute("listings", marketplaceService.getByFarmer(farmer.getId()));
        return "farmer-marketplace";
    }



    @PostMapping("/save")
    public String save(@ModelAttribute MarketplaceListing listing, @RequestParam("image") MultipartFile file, Authentication authentication) throws Exception {

        User farmer = userService.findByUsername(authentication.getName());

        if (!file.isEmpty()) {

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            Path uploadPath = Paths.get("D:/agrihub_uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(fileName);
            Files.write(filePath, file.getBytes());
            listing.setImagePath("/uploads/" + fileName);
        }

        listing.setFarmer(farmer);
        listing.setFarmerName(farmer.getUsername());
        marketplaceService.save(listing);
        return "redirect:/farmer/marketplace";
    }



    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        marketplaceService.delete(id);
        return "redirect:/farmer/marketplace";
    }



    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model){
        MarketplaceListing listing = marketplaceService.getById(id);
        model.addAttribute("listing", listing);
        return "farmer-marketplace-edit";
    }



    @PostMapping("/update")
    public String update(@ModelAttribute MarketplaceListing listing, @RequestParam("image") MultipartFile file) throws Exception {

        MarketplaceListing existing = marketplaceService.getById(listing.getId());

        if(file != null && !file.isEmpty()){
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get("D:/agrihub_uploads");
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            Path filePath = uploadPath.resolve(fileName);
            Files.write(filePath, file.getBytes());
            existing.setImagePath("/uploads/" + fileName);
        }

        existing.setCropName(listing.getCropName());
        existing.setDescription(listing.getDescription());
        existing.setPricePerKg(listing.getPricePerKg());
        existing.setQuantity(listing.getQuantity());
        existing.setLocation(listing.getLocation());
        existing.setOfferPrice(listing.getOfferPrice());

        marketplaceService.save(existing);

        return "redirect:/farmer/marketplace";
    }

}
