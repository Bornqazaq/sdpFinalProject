import system.BankingSystemFacade;

/**
 * Main application entry point demonstrating 7 design patterns:
 * 1. Decorator Pattern - Transaction processing with logging
 * 2. Observer Pattern - Fraud detection and monitoring
 * 3. Factory Pattern - Creating different applicant types
 * 4. Builder Pattern - Building complex loan applications
 * 5. Adapter Pattern - Integrating external payment systems
 * 6. Facade Pattern - Simplified banking operations interface
 * 7. Strategy Pattern - Different loan approval strategies
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("UNIFIED BANKING SYSTEM - FINAL PROJECT\n");

        // Initialize the facade for simplified access
        BankingSystemFacade facade = new BankingSystemFacade();

        // Demo 1: Individual customer loan application
        demonstrateIndividualLoan(facade);

        // Demo 2: Corporate loan application
        demonstrateCorporateLoan(facade);

        // Demo 3: Transaction processing with fraud detection
        demonstrateTransactionProcessing(facade);

        // Demo 4: Payment processing with adapter
        demonstratePaymentProcessing(facade);

        // Demo 5: System statistics
        facade.printSystemStatistics();
    }

    private static void demonstrateIndividualLoan(BankingSystemFacade facade) {

        System.out.println("\nSCENARIO 1: Individual Customer Loan Application\n");

        String applicantId = facade.createIndividualApplicant(
            "Mike Anderson",
            "N12345678",
            "+7 (701) 234-56-78"
        );

        String loanId = facade.submitLoanApplication(
            applicantId,
            500000.0,
            36,
            "Car Purchase",
            150000.0,
            "mike.anderson@gmail.com"
        );

        facade.processLoanApplication(loanId);
    }

    private static void demonstrateCorporateLoan(BankingSystemFacade facade) {

        System.out.println("\nSCENARIO 2: Corporate Loan Application\n");


        String corporateId = facade.createCorporateApplicant(
            "TechnoSoft Solutions LLP",
            "KZ123456789012",
            "+7 (727) 300-00-00"
        );

        String loanId = facade.submitLoanApplication(
            corporateId,
            5000000.0,
            60,
            "Business Expansion",
            2000000.0,
            "finance@technosoft.kz"
        );

        facade.processLoanApplication(loanId);
    }

    private static void demonstrateTransactionProcessing(BankingSystemFacade facade) {

        System.out.println("\nSCENARIO 3: Transaction Processing & Fraud Detection\n");


        // Normal transaction
        System.out.println("\n--- Test 1: Normal Transaction ---");
        facade.processTransaction(1500.0, "Kazakhstan", "ACC001", "ACC002");

        // Suspicious - High amount
        System.out.println("\n--- Test 2: High Amount Transaction ---");
        facade.processTransaction(25000.0, "Kazakhstan", "ACC003", "ACC004");

        // Suspicious - Restricted country
        System.out.println("\n--- Test 3: Restricted Country Transaction ---");
        facade.processTransaction(3000.0, "North Korea", "ACC005", "ACC006");
    }

    private static void demonstratePaymentProcessing(BankingSystemFacade facade) {

        System.out.println("\nSCENARIO 4: Payment Processing via Adapter\n");


        // Using standard payment processor
        System.out.println("\n--- Standard Payment ---");
        facade.processStandardPayment("CARD-001", 15000.0);

        // Using QR-based payment through adapter
        System.out.println("\n--- QR Payment (QPay) ---");
        facade.processQPayPayment("QR-54321", 8500.0);
    }
}
