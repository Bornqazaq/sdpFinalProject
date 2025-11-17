package payment;

/**
 * QPay Adapter - Adapter Pattern implementation
 * Adapts QPay SDK to work with our IPaymentProcessor interface
 * Follows Dependency Inversion Principle - depends on abstraction (IPaymentProcessor)
 */
public class QPayAdapter implements IPaymentProcessor {
    private final QPaySDK qpaySDK;

    public QPayAdapter() {
        this.qpaySDK = new QPaySDK();
        System.out.println("  [QPayAdapter] Initialized with " + qpaySDK.getQPayVersion());
    }

    /**
     * Adapts QPay's QR payment method to our standard payment interface
     * This is where the adaptation happens!
     */
    @Override
    public boolean processPayment(String accountId, double amount) {
        System.out.println("  [QPayAdapter] Adapting payment request for QPay...");
        
        // Convert our account ID to QPay's QR code format
        String qrCode = convertAccountToQR(accountId);
        
        // Call QPay's different interface
        boolean result = qpaySDK.initiateQRPayment(qrCode, amount);
        
        if (result) {
            System.out.println("  [QPayAdapter] Payment adapted and processed successfully");
        } else {
            System.out.println("  [QPayAdapter] Payment adaptation failed");
        }
        
        return result;
    }

    @Override
    public String getPaymentMethod() {
        return "QPay QR Code Payment (via Adapter)";
    }

    /**
     * Helper method to convert account ID to QR code format
     */
    private String convertAccountToQR(String accountId) {
        // In real implementation, this would generate actual QR code
        return "QR-" + accountId;
    }
}
