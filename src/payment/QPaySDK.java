package payment;

/**
 * QPay SDK - External third-party payment system
 * This represents an incompatible interface that needs adaptation
 * Simulates real-world scenario of integrating external payment providers
 */
public class QPaySDK {
    
    /**
     * QPay's proprietary QR code payment method
     * Different interface than our standard payment processor
     */
    public boolean initiateQRPayment(String qrCode, double paymentAmount) {
        System.out.println("  [QPay SDK] Initiating QR payment");
        System.out.println("     QR Code: " + qrCode);
        System.out.println("     Amount: " + paymentAmount + " KZT");
        
        // Simulate QPay processing
        boolean result = validateQRCode(qrCode) && paymentAmount > 0;
        
        if (result) {
            System.out.println("     QPay authorization successful");
            return true;
        } else {
            System.out.println("     QPay authorization failed");
            return false;
        }
    }

    private boolean validateQRCode(String qrCode) {
        // Simple validation
        return qrCode != null && qrCode.startsWith("QR-");
    }

    public String getQPayVersion() {
        return "QPay SDK v2.5.1";
    }
}
