package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterComplaint;
import bd.edu.seu.agrihub.renterRepositories.RenterComplaintRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RenterComplaintService {

    private final RenterComplaintRepository renterComplaintRepository;
    public RenterComplaintService(RenterComplaintRepository renterComplaintRepository) {
        this.renterComplaintRepository = renterComplaintRepository;
    }

    public void submitComplaint(String title, String type, String againstUser, String reference, String description, User renter) {

        RenterComplaint complaint = new RenterComplaint();
        complaint.setTitle(title);
        complaint.setType(type);
        complaint.setAgainstUser(againstUser);
        complaint.setReference(reference);
        complaint.setDescription(description);
        complaint.setRenter(renter);
        complaint.setStatus("PENDING");
        complaint.setCreatedAt(LocalDateTime.now());

        renterComplaintRepository.save(complaint);
    }

    public List<RenterComplaint> getComplaintsByRenter(User renter) {
        return renterComplaintRepository.findByRenter(renter);
    }

    public List<RenterComplaint> getAllComplaints() {
        return renterComplaintRepository.findAll();
    }

    public List<RenterComplaint> getPendingComplaints() {
        return renterComplaintRepository.findByStatus("PENDING");
    }

    public void markResolved(Long id) {
        RenterComplaint c = renterComplaintRepository.findById(id).orElseThrow();
        c.setStatus("RESOLVED");
        renterComplaintRepository.save(c);
    }

    public void deleteComplaint(Long id) {
        renterComplaintRepository.deleteById(id);
    }
}