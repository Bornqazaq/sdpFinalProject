package transaction;

import model.Transaction;

/**
 * Security Department - Concrete Observer
 * Initiates security checks for suspicious transactions
 */
public class SecurityDepartment implements IObserver {

    @Override
    public void update(Transaction transaction) {
        System.out.println("  [SecurityDepartment] SECURITY CHECK INITIATED");
        System.out.println("     Reviewing transaction: " + transaction.getId());
        System.out.println("     Sender verification in progress...");
        performSecurityCheck(transaction);
    }

    private void performSecurityCheck(Transaction transaction) {
        System.out.println("     Background check scheduled");
        System.out.println("     Account activity review queued");
    }
}
