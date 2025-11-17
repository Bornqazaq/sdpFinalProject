package loan;

import model.LoanApplication;

/**
 * Aggressive Loan Approval Strategy
 * Very lenient criteria for business/corporate loans
 */
public class AggressiveLoanStrategy implements ILoanApprovalStrategy {
    
    private static final double MIN_INCOME_RATIO = 0.5; // Up to 50% for corporate
    private static final int MAX_LOAN_TERM = 180; // Maximum 15 years

    @Override
    public boolean approve(LoanApplication application) {
        System.out.println("  [AggressiveStrategy] Evaluating with aggressive criteria...");
        
        double monthlyPayment = calculateMonthlyPayment(
            application.getLoanAmount(), 
            application.getLoanTerm()
        );
        
        double incomeRatio = monthlyPayment / application.getMonthlyIncome();
        
        System.out.println("     Monthly payment: $" + String.format("%.2f", monthlyPayment));
        System.out.println("     Income ratio: " + String.format("%.1f%%", incomeRatio * 100));
        
        boolean approved = incomeRatio <= MIN_INCOME_RATIO && 
                          application.getLoanTerm() <= MAX_LOAN_TERM;
        
        if (approved) {
            System.out.println("     Approved by Aggressive Strategy");
        } else {
            System.out.println("     Rejected by Aggressive Strategy");
        }
        
        return approved;
    }

    @Override
    public String getStrategyName() {
        return "Aggressive Loan Approval Strategy";
    }

    private double calculateMonthlyPayment(double principal, int months) {
        double rate = 0.15 / 12; // 15% annual rate
        return (principal * rate * Math.pow(1 + rate, months)) / 
               (Math.pow(1 + rate, months) - 1);
    }
}
