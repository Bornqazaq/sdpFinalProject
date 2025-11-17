package payment;

/**
 * Standard Payment Processor
 * Implements standard payment interface
 */
public class StandardPaymentProcessor implements IPaymentProcessor {

    @Override
    public boolean processPayment(String accountId, double amount) {
        System.out.println("  [StandardProcessor] Processing standard payment");
        System.out.println("     Account: " + accountId);
        System.out.println("     Amount: $" + amount);
        
        // Simulate payment processing
        boolean success = simulatePayment(accountId, amount);
        
        if (success) {
            System.out.println("     Payment successful");
        } else {
            System.out.println("     Payment failed");
        }
        
        return success;
    }

    @Override
    public String getPaymentMethod() {
        return "Standard Card Payment";
    }

    private boolean simulatePayment(String accountId, double amount) {
        // Simulate validation and processing
        return accountId != null && !accountId.isEmpty() && amount > 0;
    }
}
