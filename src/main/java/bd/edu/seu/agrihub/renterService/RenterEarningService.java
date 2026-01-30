package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.farmerModel.FarmerRent;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEarning;
import bd.edu.seu.agrihub.renterRepositories.RenterEarningRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RenterEarningService {

    private final RenterEarningRepository renterEarningRepository;

    public RenterEarningService(RenterEarningRepository renterEarningRepository) {
        this.renterEarningRepository =renterEarningRepository;
    }

    public void addFromBooking(FarmerRent booking) {

        RenterEarning e = new RenterEarning();
        e.setDate(LocalDate.now());
        e.setFarmerName(booking.getFarmerName());
        e.setEquipmentName(booking.getEquipment().getName());
        e.setDays(booking.getDays());
        e.setAmount(booking.getTotalAmount());
        e.setRenter(booking.getRenter());
        renterEarningRepository.save(e);
    }

    public void addManual(User renter, String farmer, String equip, int days, double amount) {

        RenterEarning e = new RenterEarning();
        e.setDate(LocalDate.now());
        e.setFarmerName(farmer);
        e.setEquipmentName(equip);
        e.setDays(days);
        e.setAmount(amount);
        e.setRenter(renter);
        renterEarningRepository.save(e);
    }

    public List<RenterEarning> getAll(User renter){
        return renterEarningRepository.findByRenter(renter);
    }

    public double total(User renter){
        return getAll(renter).stream().mapToDouble(RenterEarning::getAmount).sum();
    }

    public double today(User renter){
        return renterEarningRepository.findByRenterAndDateBetween(renter, LocalDate.now(), LocalDate.now())
                .stream().mapToDouble(RenterEarning::getAmount).sum();
    }

    public double thisMonth(User renter){
        LocalDate s = LocalDate.now().withDayOfMonth(1);
        LocalDate e = LocalDate.now();
        return renterEarningRepository.findByRenterAndDateBetween(renter,s,e).stream().mapToDouble(RenterEarning::getAmount).sum();
    }
}
