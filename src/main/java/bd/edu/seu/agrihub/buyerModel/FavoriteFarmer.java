package bd.edu.seu.agrihub.buyerModel;

import bd.edu.seu.agrihub.landingPage.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "favorite_farmers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FavoriteFarmer {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private User buyer;

    @ManyToOne
    private User farmer;
    private String phone;
    private String name;
}
