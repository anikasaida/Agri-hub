package bd.edu.seu.agrihub.farmerService;

import bd.edu.seu.agrihub.farmerModel.FarmerIncome;
import bd.edu.seu.agrihub.farmerRepositories.FarmerIncomeRepository;
import bd.edu.seu.agrihub.landingPage.User;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FarmerIncomeService {

    private final FarmerIncomeRepository farmerIncomeRepository;
    public FarmerIncomeService(FarmerIncomeRepository farmerIncomeRepository) {
        this.farmerIncomeRepository = farmerIncomeRepository;
    }

    public void addIncome(User farmer, double amount, String type, String title){
        FarmerIncome income = new FarmerIncome();
        income.setFarmer(farmer);
        income.setAmount(amount);
        income.setType(type);
        income.setTitle(title);
        farmerIncomeRepository.save(income);
    }


    public List<FarmerIncome> getRecords(User farmer){
        return farmerIncomeRepository.findByFarmerOrderByCreatedAtDesc(farmer);
    }

    public double getTotalIncome(User farmer){
        return farmerIncomeRepository.findByFarmer(farmer)
                .stream()
                .mapToDouble(FarmerIncome::getAmount)
                .sum();
    }

    public double getTotalExpense(User farmer){
        return 0;
    }

    public double getNetProfit(User farmer){
        return getTotalIncome(farmer) - getTotalExpense(farmer);
    }
}

