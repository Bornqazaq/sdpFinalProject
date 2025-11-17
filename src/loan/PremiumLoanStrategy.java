package loan;

import model.LoanApplication;

/**
 * Premium Loan Approval Strategy
 * More lenient approval criteria for high-income customers
 */
public class PremiumLoanStrategy implements ILoanApprovalStrategy {
    
    private static final double MIN_INCOME_THRESHOLD = 500000.0; // Minimum annual income
    private static final double MIN_INCOME_RATIO = 0.4; // Can go up to 40% for premium
    private static final int MAX_LOAN_TERM = 120; // Maximum 10 years for premium

    @Override
    public boolean approve(LoanApplication application) {
        System.out.println("  [PremiumStrategy] Evaluating premium loan application...");
        
        double monthlyPayment = calculateMonthlyPayment(
            application.getLoanAmount(), 
            application.getLoanTerm()
        );
        
        double incomeRatio = monthlyPayment / application.getMonthlyIncome();
        double annualIncome = application.getMonthlyIncome() * 12;
        
        System.out.println("     Annual income: $" + String.format("%.2f", annualIncome));
        System.out.println("     Monthly payment: $" + String.format("%.2f", monthlyPayment));
        System.out.println("     Income ratio: " + String.format("%.1f%%", incomeRatio * 100));
        
        boolean approved = annualIncome >= MIN_INCOME_THRESHOLD &&
                          incomeRatio <= MIN_INCOME_RATIO && 
                          application.getLoanTerm() <= MAX_LOAN_TERM;
        
        if (approved) {
            System.out.println("     Approved by Premium Strategy");
        } else {
            System.out.println("     Rejected by Premium Strategy");
            if (annualIncome < MIN_INCOME_THRESHOLD) {
                System.out.println("        Reason: Income below premium threshold");
            }
            if (incomeRatio > MIN_INCOME_RATIO) {
                System.out.println("        Reason: Income ratio too high");
            }
        }
        
        return approved;
    }

    @Override
    public String getStrategyName() {
        return "Premium Loan Approval Strategy";
    }

    private double calculateMonthlyPayment(double principal, int months) {
        double rate = 0.09 / 12; // 9% annual rate for premium customers
        return (principal * rate * Math.pow(1 + rate, months)) / 
               (Math.pow(1 + rate, months) - 1);
    }
}
