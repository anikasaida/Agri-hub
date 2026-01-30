package bd.edu.seu.agrihub.buyerService;

import bd.edu.seu.agrihub.buyerModel.BuyerComplaint;
import bd.edu.seu.agrihub.buyerRepositories.BuyerComplaintRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BuyerComplaintService {

    @Autowired
    private BuyerComplaintRepository repository;

    public void submitComplaint(String title, String type, String againstUser, String reference, String description, User buyer) {

        BuyerComplaint complaint = new BuyerComplaint();
        complaint.setTitle(title);
        complaint.setType(type);
        complaint.setAgainstUser(againstUser);
        complaint.setReference(reference);
        complaint.setDescription(description);
        complaint.setBuyer(buyer);
        complaint.setStatus("PENDING");
        complaint.setCreatedAt(LocalDateTime.now());
        repository.save(complaint);
    }


    public List<BuyerComplaint> getComplaintsByBuyer(User buyer) {
        return repository.findByBuyer(buyer);
    }

    public List<BuyerComplaint> getAllComplaints() {
        return repository.findAll();
    }


    public List<BuyerComplaint> getPendingComplaints() {
        return repository.findByStatus("PENDING");
    }

    public void markResolved(Long id) {
        BuyerComplaint c = repository.findById(id).orElseThrow();
        c.setStatus("RESOLVED");
        repository.save(c);
    }


    public void deleteComplaint(Long id) {
        repository.deleteById(id);
    }
}
