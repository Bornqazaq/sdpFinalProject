package applicant;

/**
 * Applicant interface for Factory Pattern
 * Follows Open/Closed Principle (OCP) - open for extension, closed for modification
 */
public interface IApplicant {
    String getId();
    String getType();
    String getName();
    void displayInfo();
}
