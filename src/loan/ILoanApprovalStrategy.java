package loan;

import model.LoanApplication;

/**
 * Strategy interface for loan approval
 * Follows Strategy Pattern - defines family of algorithms
 */
public interface ILoanApprovalStrategy {
    boolean approve(LoanApplication application);
    String getStrategyName();
}
