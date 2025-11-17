package applicant;

/**
 * Corporate Applicant implementation
 * Represents legal entity applying for loan
 */
public class CorporateApplicant implements IApplicant {
    private final String id;
    private final String companyName;
    private final String registrationNumber;
    private final String phoneNumber;

    public CorporateApplicant(String companyName, String registrationNumber, String phoneNumber) {
        this.id = "CORP-" + System.currentTimeMillis();
        this.companyName = companyName;
        this.registrationNumber = registrationNumber;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getType() {
        return "Corporate";
    }

    @Override
    public String getName() {
        return companyName;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("  ---------------------------------------------");
        System.out.println("  CORPORATE APPLICANT");
        System.out.println("  ---------------------------------------------");
        System.out.println("  ID       : " + id);
        System.out.println("  Company  : " + companyName);
        System.out.println("  Reg. No. : " + registrationNumber);
        System.out.println("  Phone    : " + phoneNumber);
        System.out.println("  ---------------------------------------------");
    }
}
