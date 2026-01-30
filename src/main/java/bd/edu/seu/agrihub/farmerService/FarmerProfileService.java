package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.FarmerProfile;
import bd.edu.seu.agrihub.farmerRepositories.FarmerProfileRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmerProfileService {

    @Autowired
    private FarmerProfileRepository farmerProfileRepository;

    public FarmerProfile getByUser(User user){
        return farmerProfileRepository.findByUser(user);
    }

    public FarmerProfile save(FarmerProfile profile){
        return farmerProfileRepository.save(profile);
    }
}
