package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterActiveRental;
import bd.edu.seu.agrihub.renterRepositories.RenterActiveRentalRepository;
import bd.edu.seu.agrihub.renterRepositories.RenterEquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RenterActiveRentalService {

    private final RenterActiveRentalRepository renterActiveRentalRepository;
    private final RenterEquipmentRepository renterEquipmentRepository;
    public RenterActiveRentalService(RenterActiveRentalRepository renterActiveRentalRepository, RenterEquipmentRepository renterEquipmentRepository) {
        this.renterActiveRentalRepository =  renterActiveRentalRepository;
        this.renterEquipmentRepository = renterEquipmentRepository;
    }



    public List<RenterActiveRental> getActiveRentals(User renter){
        return renterActiveRentalRepository.findByRenterAndCompletedFalse(renter);
    }



    public void markReturned(Long id){
        RenterActiveRental rental = renterActiveRentalRepository.findById(id).orElseThrow();
        rental.setCompleted(true);
        rental.getEquipment().setAvailable(true);
        renterEquipmentRepository.save(rental.getEquipment());
        renterActiveRentalRepository.save(rental);
    }
}
