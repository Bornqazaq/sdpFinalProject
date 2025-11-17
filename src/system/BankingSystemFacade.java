package system;

import applicant.*;
import loan.*;
import model.*;
import payment.*;
import transaction.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Banking System Facade - Facade Pattern implementation
 * Provides simplified interface to complex subsystems
 * Integrates all design patterns into a cohesive system
 * 
 * This facade demonstrates:
 * 1. Decorator Pattern - Transaction processing
 * 2. Observer Pattern - Fraud monitoring
 * 3. Factory Pattern - Applicant creation
 * 4. Builder Pattern - Loan application building
 * 5. Adapter Pattern - Payment processing
 * 6. Strategy Pattern - Loan approval strategies
 * 7. Facade Pattern - Unified interface
 */
public class BankingSystemFacade {
    
    // Subsystem components
    private final ITransactionProcessor transactionProcessor;
    private final TransactionMonitor transactionMonitor;
    private final Map<String, IApplicant> applicants;
    private final Map<String, LoanApplication> loanApplications;
    private final IPaymentProcessor standardPayment;
    private final IPaymentProcessor qpayPayment;
    
    // Statistics tracking
    private int transactionCount = 0;
    private int loanApplicationCount = 0;

    public BankingSystemFacade() {
        // Initialize Decorator Pattern - layered transaction processing
        this.transactionProcessor = new LoggingDecorator(
            new ValidationDecorator(
                new BasicTransactionProcessor()
            )
        );

        // Initialize Observer Pattern - fraud detection system
        this.transactionMonitor = new TransactionMonitor();
        this.transactionMonitor.addObserver(new FraudAlertService());
        this.transactionMonitor.addObserver(new SecurityDepartment());
        this.transactionMonitor.addObserver(new AuditLogger());

        // Initialize storage
        this.applicants = new HashMap<>();
        this.loanApplications = new HashMap<>();

        // Initialize Adapter Pattern - payment processors
        this.standardPayment = new StandardPaymentProcessor();
        this.qpayPayment = new QPayAdapter();

        System.out.println("Banking System Facade initialized successfully");
        System.out.println("All subsystems are ready\n");
    }

    /**
     * Creates individual applicant using Factory Pattern
     */
    public String createIndividualApplicant(String name, String passport, String phone) {
        System.out.println("\n[Factory] Creating Individual Applicant...");
        IApplicant applicant = ApplicantFactory.createIndividualApplicant(name, passport, phone);
        applicants.put(applicant.getId(), applicant);
        applicant.displayInfo();
        return applicant.getId();
    }

    /**
     * Creates corporate applicant using Factory Pattern
     */
    public String createCorporateApplicant(String company, String regNumber, String phone) {
        System.out.println("\n[Factory] Creating Corporate Applicant...");
        IApplicant applicant = ApplicantFactory.createCorporateApplicant(company, regNumber, phone);
        applicants.put(applicant.getId(), applicant);
        applicant.displayInfo();
        return applicant.getId();
    }

    /**
     * Submits loan application using Builder Pattern
     */
    public String submitLoanApplication(String applicantId, double amount, int term, 
                                       String purpose, double income, String email) {
        System.out.println("\n[Builder] Building Loan Application...");
        
        IApplicant applicant = applicants.get(applicantId);
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant not found: " + applicantId);
        }

        LoanApplication application = new LoanApplicationBuilder()
            .setApplicantId(applicantId)
            .setApplicantName(applicant.getName())
            .setApplicantType(applicant.getType())
            .setLoanAmount(amount)
            .setLoanTerm(term)
            .setPurpose(purpose)
            .setMonthlyIncome(income)
            .setPhoneNumber(email)
            .setEmail(email)
            .build();

        loanApplications.put(application.getId(), application);
        loanApplicationCount++;
        
        System.out.println(application);
        return application.getId();
    }

    /**
     * Processes loan application using Strategy Pattern
     */
    public void processLoanApplication(String loanId) {
        System.out.println("\n[Strategy] Processing Loan Application...");
        
        LoanApplication application = loanApplications.get(loanId);
        if (application == null) {
            throw new IllegalArgumentException("Loan application not found: " + loanId);
        }

        // Select strategy based on applicant type and amount
        ILoanApprovalStrategy strategy = selectStrategy(application);
        System.out.println("  Selected: " + strategy.getStrategyName());
        
        boolean approved = strategy.approve(application);
        
        if (approved) {
            application.setStatus(LoanApplication.LoanStatus.APPROVED);
            System.out.println("\n  Loan Application APPROVED!");
        } else {
            application.setStatus(LoanApplication.LoanStatus.REJECTED);
            System.out.println("\n  Loan Application REJECTED");
        }
    }

    /**
     * Selects appropriate approval strategy
     */
    private ILoanApprovalStrategy selectStrategy(LoanApplication application) {
        if (application.getApplicantType().equals("Corporate")) {
            return new AggressiveLoanStrategy();
        } else if (application.getMonthlyIncome() >= 500000.0 / 12) {
            return new PremiumLoanStrategy();
        } else {
            return new StandardLoanStrategy();
        }
    }

    /**
     * Processes transaction using Decorator and Observer patterns
     */
    public void processTransaction(double amount, String country, String from, String to) {
        System.out.println("\nProcessing Transaction...");
        
        Transaction transaction = new Transaction(amount, country, from, to);
        
        // Use Decorator Pattern for processing
        transactionProcessor.process(transaction);
        
        // Use Observer Pattern for monitoring
        transactionMonitor.checkTransaction(transaction);
        
        transactionCount++;
    }

    /**
     * Processes standard payment
     */
    public void processStandardPayment(String accountId, double amount) {
        System.out.println("\nProcessing Payment...");
        System.out.println("  Method: " + standardPayment.getPaymentMethod());
        standardPayment.processPayment(accountId, amount);
    }

    /**
     * Processes QPay payment using Adapter Pattern
     */
    public void processQPayPayment(String qrCode, double amount) {
        System.out.println("\nProcessing QPay Payment...");
        System.out.println("  Method: " + qpayPayment.getPaymentMethod());
        qpayPayment.processPayment(qrCode, amount);
    }

    /**
     * Prints system statistics
     */
    public void printSystemStatistics() {
        System.out.println("\n============================================================");
        System.out.println("SYSTEM STATISTICS");
        System.out.println("============================================================");
        System.out.println("\n------------------------------------------------------------");
        System.out.println("           BANKING SYSTEM STATISTICS");
        System.out.println("------------------------------------------------------------");
        System.out.println(" System Name         : Unified Banking System");
        System.out.println(" Version             : 1.0.0");
        System.out.println(" Bank Name           : KazakhBank");
        System.out.println("------------------------------------------------------------");
        System.out.println(" Total Applicants    : " + applicants.size());
        System.out.println(" Loan Applications   : " + loanApplicationCount);
        System.out.println(" Transactions        : " + transactionCount);
        System.out.println("------------------------------------------------------------");
    }
}
