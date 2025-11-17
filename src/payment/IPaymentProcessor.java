package payment;

/**
 * Payment processor interface for Adapter Pattern
 * Provides unified interface for different payment systems
 */
public interface IPaymentProcessor {
    boolean processPayment(String accountId, double amount);
    String getPaymentMethod();
}
