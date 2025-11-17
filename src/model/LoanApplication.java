package model;

import applicant.LoanApplicationBuilder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Loan Application model class
 * Works with Builder pattern for complex object construction
 */
public class LoanApplication {
    private final String id;
    private final String applicantId;
    private final String applicantName;
    private final String applicantType;
    private final double loanAmount;
    private final int loanTerm;
    private final String purpose;
    private final double monthlyIncome;
    private final String phoneNumber;
    private final String email;
    private final LocalDateTime applicationDate;
    private LoanStatus status;

    public enum LoanStatus {
        PENDING, APPROVED, REJECTED, UNDER_REVIEW
    }

    public LoanApplication(LoanApplicationBuilder builder) {
        this.id = "LOAN-" + System.currentTimeMillis();
        this.applicantId = builder.getApplicantId();
        this.applicantName = builder.getApplicantName();
        this.applicantType = builder.getApplicantType();
        this.loanAmount = builder.getLoanAmount();
        this.loanTerm = builder.getLoanTerm();
        this.purpose = builder.getPurpose();
        this.monthlyIncome = builder.getMonthlyIncome();
        this.phoneNumber = builder.getPhoneNumber();
        this.email = builder.getEmail();
        this.applicationDate = LocalDateTime.now();
        this.status = LoanStatus.PENDING;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getApplicantId() {
        return applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantType() {
        return applicantType;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public int getLoanTerm() {
        return loanTerm;
    }

    public String getPurpose() {
        return purpose;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
            "------------------------------------------------------------\n" +
            "           LOAN APPLICATION DETAILS\n" +
            "------------------------------------------------------------\n" +
            " Application ID  : %s\n" +
            " Applicant       : %s\n" +
            " Type            : %s\n" +
            " Loan Amount     : $%.2f\n" +
            " Loan Term       : %d months\n" +
            " Purpose         : %s\n" +
            " Monthly Income  : $%.2f\n" +
            " Phone           : %s\n" +
            " Email           : %s\n" +
            " Application Date: %s\n" +
            " Status          : %s\n" +
            "------------------------------------------------------------",
            id, applicantName, applicantType, loanAmount, loanTerm, purpose,
            monthlyIncome, phoneNumber, email, applicationDate.format(formatter), status
        );
    }
}
