package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.farmerModel.FarmerRent;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import bd.edu.seu.agrihub.farmerRepositories.FarmerRentRepository;
import bd.edu.seu.agrihub.renterRepositories.RenterEquipmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class RentalBookingService {

    private final FarmerRentRepository farmerRentRepository;
    private final RenterEquipmentRepository equipmentRepo;
    public RentalBookingService(FarmerRentRepository farmerRentRepository, RenterEquipmentRepository equipmentRepo) {
        this.farmerRentRepository = farmerRentRepository;
        this.equipmentRepo = equipmentRepo;
    }

    public List<FarmerRent> getRequestsForRenter(User renter) {
        return farmerRentRepository.findByRenter(renter);
    }

    public void approve(Long bookingId) {
        FarmerRent booking = farmerRentRepository.findById(bookingId).orElseThrow();
        booking.setStatus(FarmerRent.Status.APPROVED);
        RenterEquipment eq = booking.getEquipment();
        eq.setAvailable(false);
        equipmentRepo.save(eq);
        farmerRentRepository.save(booking);
    }

    public void reject(Long bookingId) {
        FarmerRent booking = farmerRentRepository.findById(bookingId).orElseThrow();
        booking.setStatus(FarmerRent.Status.REJECTED);
        farmerRentRepository.save(booking);
    }

    public void complete(Long bookingId) {
        FarmerRent booking =farmerRentRepository.findById(bookingId).orElseThrow();
        booking.setStatus(FarmerRent.Status.COMPLETED);
        RenterEquipment eq = booking.getEquipment();
        eq.setAvailable(true);
        equipmentRepo.save(eq);
        farmerRentRepository.save(booking);
    }


    public List<FarmerRent> getEarnings(User renter) {
        return farmerRentRepository.findByRenterAndStatus(renter, FarmerRent.Status.COMPLETED);
    }


}
