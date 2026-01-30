package bd.edu.seu.agrihub.farmerController;

import bd.edu.seu.agrihub.farmerModel.FarmerIncome;
import bd.edu.seu.agrihub.farmerService.FarmerIncomeService;
import bd.edu.seu.agrihub.landingPage.User;
import bd.edu.seu.agrihub.landingPage.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/farmer/income")
public class FarmerIncomeController {

    private final FarmerIncomeService farmerIncomeService;
    private final UserService userService;

    public FarmerIncomeController(FarmerIncomeService farmerIncomeService, UserService userService) {
        this.farmerIncomeService = farmerIncomeService;
        this.userService = userService;
    }

    @GetMapping
    public String incomePage(Authentication auth, Model model){

        User farmer = userService.findByUsername(auth.getName());

        double totalIncome = farmerIncomeService.getTotalIncome(farmer);
        double totalExpense = farmerIncomeService.getTotalExpense(farmer);
        double netProfit = totalIncome - totalExpense;

        List<FarmerIncome> records = farmerIncomeService.getRecords(farmer);

        model.addAttribute("totalIncome", totalIncome);
        model.addAttribute("totalExpense", totalExpense);
        model.addAttribute("netProfit", netProfit);
        model.addAttribute("records", farmerIncomeService.getRecords(farmer));

        return "farmer-income-expense";
    }
}
