package applicant;

/**
 * Applicant Factory - Factory Pattern implementation
 * Creates different types of applicants
 * Follows Open/Closed Principle - can add new applicant types easily
 */
public class ApplicantFactory {
    
    public enum ApplicantType {
        INDIVIDUAL, CORPORATE
    }

    /**
     * Factory method to create applicants
     * Follows Single Responsibility Principle - only creates applicants
     */
    public static IApplicant createApplicant(ApplicantType type, String param1, String param2, String param3) {
        switch (type) {
            case INDIVIDUAL:
                return new IndividualApplicant(param1, param2, param3);
            case CORPORATE:
                return new CorporateApplicant(param1, param2, param3);
            default:
                throw new IllegalArgumentException("Unknown applicant type: " + type);
        }
    }

    public static IApplicant createIndividualApplicant(String name, String passportNumber, String phoneNumber) {
        return createApplicant(ApplicantType.INDIVIDUAL, name, passportNumber, phoneNumber);
    }

    public static IApplicant createCorporateApplicant(String companyName, String registrationNumber, String phoneNumber) {
        return createApplicant(ApplicantType.CORPORATE, companyName, registrationNumber, phoneNumber);
    }
}
