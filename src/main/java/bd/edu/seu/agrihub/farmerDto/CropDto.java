package bd.edu.seu.agrihub.farmerDto;

import java.time.LocalDate;

public record CropDto(String cropName, Long landId, LocalDate plantDate
) {}
