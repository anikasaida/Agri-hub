package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterProfile;
import bd.edu.seu.agrihub.renterRepositories.RenterProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Service
public class RenterProfileService {

    private final RenterProfileRepository renterProfileRepository;

    private final String uploadDir = "D:/agrihub_uploads/profile/";

    public RenterProfileService(RenterProfileRepository renterProfileRepository) {
        this.renterProfileRepository = renterProfileRepository;
    }

    public RenterProfile getOrCreate(User user) {
        return renterProfileRepository.findByUser(user).orElseGet(() -> {
            RenterProfile p = new RenterProfile();
            p.setUser(user);
            return renterProfileRepository.save(p);
        });
    }

    public void updateProfile(User user, String nickName, String gender, String country, String language, String timeZone, MultipartFile imageFile) throws Exception {
        RenterProfile profile = getOrCreate(user);
        profile.setNickName(nickName);
        profile.setGender(gender);
        profile.setCountry(country);
        profile.setLanguage(language);
        profile.setTimeZone(timeZone);

        if (imageFile != null && !imageFile.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
            File dest = new File(uploadDir + fileName);
            dest.getParentFile().mkdirs();
            imageFile.transferTo(dest);
            profile.setProfileImage(fileName);
        }

        renterProfileRepository.save(profile);
    }
}
