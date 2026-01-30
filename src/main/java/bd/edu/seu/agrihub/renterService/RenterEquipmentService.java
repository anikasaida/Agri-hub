package bd.edu.seu.agrihub.renterService;

import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.renterModel.RenterEquipment;
import bd.edu.seu.agrihub.renterRepositories.RenterEquipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@Service
public class RenterEquipmentService {

    private final RenterEquipmentRepository renterEquipmentRepository;

    private final String uploadDir = "D:/agrihub_uploads/";

    public RenterEquipmentService(RenterEquipmentRepository renterEquipmentRepository) {
        this.renterEquipmentRepository = renterEquipmentRepository;
    }

    public List<RenterEquipment> getByRenter(User renter){
        return renterEquipmentRepository.findByRenter(renter);
    }
    public List<RenterEquipment> getAllEquipments(){
        return renterEquipmentRepository.findAll();
    }



    public List<RenterEquipment> getAvailableEquipments() {
        return renterEquipmentRepository.findByAvailableTrue();
    }

    public RenterEquipment getById(Long id) {
        return renterEquipmentRepository.findById(id).orElseThrow();
    }

    public void saveEquipment(User renter, String name, String description, double pricePerDay, MultipartFile imageFile) throws Exception {

        String fileName = imageFile.getOriginalFilename();
        File dest = new File(uploadDir + fileName);
        imageFile.transferTo(dest);
        RenterEquipment eq = new RenterEquipment();
        eq.setName(name);
        eq.setDescription(description);
        eq.setPricePerDay(pricePerDay);
        eq.setImage(fileName);
        eq.setRenter(renter);
        eq.setAvailable(true);
        renterEquipmentRepository.save(eq);
    }


    public void updateEquipment(Long id, User renter, String name, String description, double pricePerDay, MultipartFile imageFile) throws Exception {
        RenterEquipment eq = getById(id);
        if(!eq.getRenter().getId().equals(renter.getId())){
            throw new RuntimeException("Unauthorized update");
        }

        eq.setName(name);
        eq.setDescription(description);
        eq.setPricePerDay(pricePerDay);
        if(imageFile != null && !imageFile.isEmpty()) {
            String fileName = imageFile.getOriginalFilename();
            File dest = new File(uploadDir + fileName);
            imageFile.transferTo(dest);
            eq.setImage(fileName);
        }
        renterEquipmentRepository.save(eq);
    }

    public void delete(Long id, User renter){
        RenterEquipment eq = getById(id);
        if(!eq.getRenter().getId().equals(renter.getId())){
            throw new RuntimeException("Unauthorized delete attempt");
        }

        renterEquipmentRepository.delete(eq);
    }
}
