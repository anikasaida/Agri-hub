package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.FarmerRent;
import bd.edu.seu.agrihub.farmerRepositories.FarmerRentRepository;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import bd.edu.seu.agrihub.renterRepositories.RenterEquipmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FarmerRentService {

    private final FarmerRentRepository farmerRentRepository;
    private final RenterEquipmentRepository renterEquipmentRepository;

    public FarmerRentService(FarmerRentRepository farmerRentRepository, RenterEquipmentRepository renterEquipmentRepository) {
        this.farmerRentRepository = farmerRentRepository;
        this.renterEquipmentRepository = renterEquipmentRepository;
    }

    public void createBooking(User farmer, RenterEquipment equipment, String name, String phone, String location, String payment, int days) {

        FarmerRent booking = new FarmerRent();
        booking.setEquipment(equipment);
        booking.setFarmer(farmer);
        booking.setRenter(equipment.getRenter());
        booking.setFarmerName(name);
        booking.setPhone(phone);
        booking.setLocation(location);
        booking.setPaymentMethod(payment);
        booking.setDays(days);
        booking.setTotalAmount(days * equipment.getPricePerDay());
        booking.setStartDate(LocalDate.now());
        booking.setEndDate(LocalDate.now().plusDays(days));
        booking.setStatus(FarmerRent.Status.PENDING);
        equipment.setAvailable(false);
        renterEquipmentRepository.save(equipment);
        farmerRentRepository.save(booking);
    }



    public List<RenterEquipment> getAvailableEquipments() {
        return renterEquipmentRepository.findByAvailableTrue();
    }



    public List<FarmerRent> getHistory(User farmer) {
        return farmerRentRepository.findByFarmer(farmer);
    }
}
