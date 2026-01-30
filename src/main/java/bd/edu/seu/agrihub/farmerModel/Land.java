package bd.edu.seu.agrihub.farmerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lands")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Land {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double area;
    private String soilType;
    private String location;
    private String description;
    private String status;

    @OneToMany(mappedBy = "land", cascade = CascadeType.ALL)
    private List<Crop> crops = new ArrayList<>();


    @ManyToOne
    private User farmer;
}

