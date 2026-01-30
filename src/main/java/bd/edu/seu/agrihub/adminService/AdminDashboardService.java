package bd.edu.seu.agrihub.adminService;

import bd.edu.seu.agrihub.adminModel.DashboardComplaintDTO;
import bd.edu.seu.agrihub.buyerModel.BuyerComplaint;
import bd.edu.seu.agrihub.buyerRepositories.BuyerComplaintRepository;
import bd.edu.seu.agrihub.renterModel.RenterComplaint;
import bd.edu.seu.agrihub.renterRepositories.RenterComplaintRepository;
import bd.edu.seu.agrihub.landingPage.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class AdminDashboardService {

    private final UserRepository userRepository;
    private final BuyerComplaintRepository buyerComplaintRepository;
    private final RenterComplaintRepository renterComplaintRepository;

    public AdminDashboardService(UserRepository userRepository, BuyerComplaintRepository buyerComplaintRepository, RenterComplaintRepository renterComplaintRepository) {
        this.userRepository = userRepository;
        this.buyerComplaintRepository = buyerComplaintRepository;
        this.renterComplaintRepository = renterComplaintRepository;
    }

    public long totalUsers() {
        return userRepository.count();
    }

    public long totalFarmers() {
        return userRepository.countByRole("FARMER");
    }

    public long totalBuyers() {
        return userRepository.countByRole("BUYER");
    }

    public long totalRenters() {
        return userRepository.countByRole("RENTER");
    }

    public List<DashboardComplaintDTO> recentPendingComplaints() {

        List<DashboardComplaintDTO> list = new ArrayList<>();

        for (BuyerComplaint c : buyerComplaintRepository.findByStatus("PENDING")) {
            list.add(new DashboardComplaintDTO(
                    c.getId(),
                    c.getType(),
                    c.getBuyer().getUsername(),
                    c.getAgainstUser(),
                    c.getStatus(),
                    c.getCreatedAt()
            ));
        }

        for (RenterComplaint c :renterComplaintRepository.findByStatus("PENDING")) {
            list.add(new DashboardComplaintDTO(
                    c.getId(),
                    c.getType(),
                    c.getRenter().getUsername(),
                    c.getAgainstUser(),
                    c.getStatus(),
                    c.getCreatedAt()
            ));
        }

        list.sort(Comparator.comparing(DashboardComplaintDTO::getCreatedAt).reversed());

        return list.stream().limit(5).toList();
    }
}
