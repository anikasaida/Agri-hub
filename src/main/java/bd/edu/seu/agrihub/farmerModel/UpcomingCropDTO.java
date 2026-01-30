package bd.edu.seu.agrihub.farmerModel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpcomingCropDTO {
    private String cropName;
    private int daysLeft;
}