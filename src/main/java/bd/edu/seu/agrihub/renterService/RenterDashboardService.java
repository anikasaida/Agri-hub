package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;
import bd.edu.seu.agrihub.farmerModel.FarmerRent;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RenterDashboardService {

    private final RenterEquipmentService renterEquipmentService;
    private final RenterEarningService renterEarningService;
    private final RentalBookingService rentalBookingService;
    public RenterDashboardService(RenterEquipmentService renterEquipmentService, RenterEarningService renterEarningService, RentalBookingService rentalBookingService) {
        this.renterEquipmentService = renterEquipmentService;
        this.renterEarningService = renterEarningService;
        this.rentalBookingService = rentalBookingService;
    }

    public int totalEquipment(User renter) {
        return renterEquipmentService.getByRenter(renter).size();
    }

    public double thisMonthEarning(User renter) {
        return renterEarningService.thisMonth(renter);
    }

    public List<FarmerRent> pendingBookings(User renter) {
        return rentalBookingService.getRequestsForRenter(renter)
                .stream()
                .filter(b -> b.getStatus() == FarmerRent.Status.PENDING)
                .toList();
    }

    public List<FarmerRent> activeRentals(User renter) {
        return rentalBookingService.getRequestsForRenter(renter)
                .stream()
                .filter(b -> b.getStatus() == FarmerRent.Status.APPROVED)
                .toList();
    }
}

