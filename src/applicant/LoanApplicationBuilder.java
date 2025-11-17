package applicant;

import model.LoanApplication;

/**
 * Loan Application Builder - Builder Pattern implementation
 * Constructs complex LoanApplication objects step by step
 * Follows Single Responsibility Principle - only builds loan applications
 */
public class LoanApplicationBuilder {
    private String applicantId;
    private String applicantName;
    private String applicantType;
    private double loanAmount;
    private int loanTerm;
    private String purpose;
    private double monthlyIncome;
    private String phoneNumber;
    private String email;

    public LoanApplicationBuilder setApplicantId(String applicantId) {
        this.applicantId = applicantId;
        return this;
    }

    public LoanApplicationBuilder setApplicantName(String applicantName) {
        this.applicantName = applicantName;
        return this;
    }

    public LoanApplicationBuilder setApplicantType(String applicantType) {
        this.applicantType = applicantType;
        return this;
    }

    public LoanApplicationBuilder setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
        return this;
    }

    public LoanApplicationBuilder setLoanTerm(int loanTerm) {
        this.loanTerm = loanTerm;
        return this;
    }

    public LoanApplicationBuilder setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }

    public LoanApplicationBuilder setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
        return this;
    }

    public LoanApplicationBuilder setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public LoanApplicationBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    /**
     * Builds and returns the final LoanApplication object
     */
    public LoanApplication build() {
        validateFields();
        return new LoanApplication(this);
    }

    /**
     * Validates required fields before building
     */
    private void validateFields() {
        if (applicantName == null || applicantName.isEmpty()) {
            throw new IllegalStateException("Applicant name is required");
        }
        if (loanAmount <= 0) {
            throw new IllegalStateException("Loan amount must be positive");
        }
        if (loanTerm <= 0) {
            throw new IllegalStateException("Loan term must be positive");
        }
    }

    // Getters for LoanApplication constructor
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
}
