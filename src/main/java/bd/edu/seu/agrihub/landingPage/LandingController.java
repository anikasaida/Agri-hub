package bd.edu.seu.agrihub.landingPage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LandingController {

    @GetMapping("/")
    public String landing(){
        return "landing";
    }
}
