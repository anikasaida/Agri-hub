package bd.edu.seu.agrihub.buyerController;

import bd.edu.seu.agrihub.buyerModel.BuyerProfile;
import bd.edu.seu.agrihub.buyerService.BuyerProfileService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
@RequestMapping("/buyer")
public class BuyerProfileController {

    @Autowired
    private UserService userService;
    @Autowired
    private BuyerProfileService buyerProfileService;

    @GetMapping("/profile")
    public String profile(Model model, Authentication auth){

        User user = userService.findByUsername(auth.getName());
        BuyerProfile profile = buyerProfileService.getByUser(user);
        if(profile == null){
            profile = new BuyerProfile();
            profile.setUser(user);
        }
        model.addAttribute("user", user);
        model.addAttribute("profile", profile);

        return "buyer-profile";
    }

    @PostMapping("/profile/update")
    public String update(BuyerProfile formProfile, Authentication auth, @RequestParam(required = false) MultipartFile imageFile) throws Exception {

        User user = userService.findByUsername(auth.getName());
        BuyerProfile profile = buyerProfileService.getByUser(user);
        if(profile == null){
            profile = new BuyerProfile();
            profile.setUser(user);
        }

        profile.setFullName(formProfile.getFullName());
        profile.setGender(formProfile.getGender());
        profile.setAge(formProfile.getAge());
        profile.setPhone(formProfile.getPhone());
        profile.setAddress(formProfile.getAddress());

        if(imageFile != null && !imageFile.isEmpty()){
            String uploadDir = "D:/agrihub_uploads/";
            String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
            Path path = Paths.get(uploadDir + fileName);
            Files.copy(imageFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            profile.setImagePath("/uploads/" + fileName);
        }

        buyerProfileService.save(profile);
        return "redirect:/buyer/profile";
    }


}

