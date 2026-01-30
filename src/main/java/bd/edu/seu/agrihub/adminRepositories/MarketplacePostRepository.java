package bd.edu.seu.agrihub.adminRepositories;

import bd.edu.seu.agrihub.adminModel.MarketplacePost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarketplacePostRepository extends JpaRepository<MarketplacePost, Long> {

    List<MarketplacePost> findByUser_Role(String role);}