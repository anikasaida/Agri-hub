package bd.edu.seu.agrihub.adminRepositories;

import bd.edu.seu.agrihub.adminModel.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findTop5ByOrderByIdDesc();
}
