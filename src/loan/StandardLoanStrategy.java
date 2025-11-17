package loan;

import model.LoanApplication;

/**
 * Standard Loan Approval Strategy
 * Implements Strategy Pattern with standard approval criteria
 */
public class StandardLoanStrategy implements ILoanApprovalStrategy {
    
    private static final double MIN_INCOME_RATIO = 0.3; // Loan payment should not exceed 30% of income
    private static final int MAX_LOAN_TERM = 84; // Maximum 7 years

    @Override
    public boolean approve(LoanApplication application) {
        System.out.println("  [StandardStrategy] Evaluating loan application...");
        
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
            System.out.println("     Approved by Standard Strategy");
        } else {
            System.out.println("     Rejected by Standard Strategy");
            if (incomeRatio > MIN_INCOME_RATIO) {
                System.out.println("        Reason: Income ratio too high");
            }
            if (application.getLoanTerm() > MAX_LOAN_TERM) {
                System.out.println("        Reason: Loan term exceeds maximum");
            }
        }
        
        return approved;
    }

    @Override
    public String getStrategyName() {
        return "Standard Loan Approval Strategy";
    }

    private double calculateMonthlyPayment(double principal, int months) {
        double rate = 0.12 / 12; // 12% annual rate
        return (principal * rate * Math.pow(1 + rate, months)) / 
               (Math.pow(1 + rate, months) - 1);
    }
}
