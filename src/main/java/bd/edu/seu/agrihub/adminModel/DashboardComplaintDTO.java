package bd.edu.seu.agrihub.adminModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardComplaintDTO {

    private Long id;
    private String type;
    private String raisedBy;
    private String againstUser;
    private String status;
    private LocalDateTime createdAt;
}