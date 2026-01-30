package bd.edu.seu.agrihub.adminService;

import bd.edu.seu.agrihub.buyerModel.BuyerComplaint;
import bd.edu.seu.agrihub.buyerRepositories.BuyerComplaintRepository;
import bd.edu.seu.agrihub.renterModel.RenterComplaint;
import bd.edu.seu.agrihub.renterRepositories.RenterComplaintRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminComplaintService {

    private final BuyerComplaintRepository buyerComplaintRepository;
    private final RenterComplaintRepository renterComplaintRepository;
    public AdminComplaintService(BuyerComplaintRepository buyerComplaintRepository, RenterComplaintRepository renterComplaintRepository) {
        this.buyerComplaintRepository =buyerComplaintRepository;
        this.renterComplaintRepository = renterComplaintRepository;
    }

    public List<Object> getAll() {
        List<Object> all = new ArrayList<>();
        all.addAll(buyerComplaintRepository.findAll());
        all.addAll(renterComplaintRepository.findAll());
        return all;
    }

    public void approve(Long id) {
        updateStatus(id, "APPROVED");
    }

    public void reject(Long id) {
        updateStatus(id, "REJECTED");
    }

    public void resolve(Long id) {
        updateStatus(id, "RESOLVED");
    }

    private void updateStatus(Long id, String status) {

        Optional<BuyerComplaint> buyerOpt = buyerComplaintRepository.findById(id);
        if (buyerOpt.isPresent()) {
            BuyerComplaint c = buyerOpt.get();
            c.setStatus(status);
            buyerComplaintRepository.save(c);
            return;
        }

        Optional<RenterComplaint> renterOpt = renterComplaintRepository.findById(id);
        if (renterOpt.isPresent()) {
            RenterComplaint c = renterOpt.get();
            c.setStatus(status);
            renterComplaintRepository.save(c);
            return;
        }

        throw new RuntimeException("Complaint not found with id = " + id);
    }

    public void reply(Long id, String msg) {

        Optional<BuyerComplaint> buyerOpt =buyerComplaintRepository.findById(id);
        if (buyerOpt.isPresent()) {
            BuyerComplaint c = buyerOpt.get();
            c.setAdminReply(msg);
            c.setRepliedAt(LocalDateTime.now());
            buyerComplaintRepository.save(c);
            return;
        }

        Optional<RenterComplaint> renterOpt = renterComplaintRepository.findById(id);
        if (renterOpt.isPresent()) {
            RenterComplaint c = renterOpt.get();
            c.setAdminReply(msg);
            c.setRepliedAt(LocalDateTime.now());
            renterComplaintRepository.save(c);
            return;
        }

        throw new RuntimeException("Complaint not found with id = " + id);
    }
}


