package applicant;

/**
 * Individual Applicant implementation
 * Represents physical person applying for loan
 */
public class IndividualApplicant implements IApplicant {
    private final String id;
    private final String name;
    private final String passportNumber;
    private final String phoneNumber;

    public IndividualApplicant(String name, String passportNumber, String phoneNumber) {
        this.id = "IND-" + System.currentTimeMillis();
        this.name = name;
        this.passportNumber = passportNumber;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getType() {
        return "Individual";
    }

    @Override
    public String getName() {
        return name;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("  ---------------------------------------------");
        System.out.println("  INDIVIDUAL APPLICANT");
        System.out.println("  ---------------------------------------------");
        System.out.println("  ID       : " + id);
        System.out.println("  Name     : " + name);
        System.out.println("  Passport : " + passportNumber);
        System.out.println("  Phone    : " + phoneNumber);
        System.out.println("  ---------------------------------------------");
    }
}
