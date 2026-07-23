package reports;

import models.Violation;
import java.util.List;

public class ReportService {

    public void generateReport(String plate, List<Violation> violations) {
        double totalAmount = 0;
        for (Violation v : violations) {
            totalAmount += v.fine.amount;
        }

        
        System.out.println("Traffic for car " + plate);
        System.out.println("Total amount: " + totalAmount + " EGP");
        System.out.println("Violations:");

        if (violations.isEmpty()) {
            System.out.println("- No violations found");
        } else {
            for (Violation v : violations) {
                System.out.println("- " + v.fine.reason + " : " + (int) v.fine.amount + " EGP");
            }
        }
        System.out.println(); 
    }
}