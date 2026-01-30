package bd.edu.seu.agrihub.buyerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "buyer_complaints")
public class BuyerComplaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String type;
    private String againstUser;
    private String reference;

    @Column(length = 3000)
    private String description;
    private String status = "PENDING";
    private LocalDateTime createdAt;

    @Column(length = 3000)
    private String adminReply;

    private LocalDateTime repliedAt;
    private String raisedByUsername;
    @ManyToOne
    @JoinColumn(name = "buyer_id")
    private User buyer;
}
