package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.Land;
import bd.edu.seu.agrihub.farmerRepositories.LandRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LandService {

    private final LandRepository landRepository;
    public LandService(LandRepository landRepository) {
        this.landRepository = landRepository;
    }

    public Land save(Land land, User farmer){
        land.setFarmer(farmer);
        land.setStatus("AVAILABLE");
        return landRepository.save(land);
    }

    public List<Land> getAll(){
        return landRepository.findAll();
    }


    public void markBooked(Land land){
        land.setStatus("BOOKED");
        landRepository.save(land);
    }


    public List<Land> getMyLands(String username){
        return landRepository.findByFarmer_Username(username);
    }


    public Land getById(Long id){
        return landRepository.findById(id).orElse(null);
    }



    public void delete(Long id){
        landRepository.deleteById(id);
    }

}

