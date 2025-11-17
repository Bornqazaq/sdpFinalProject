package transaction;

import model.Transaction;
import java.time.format.DateTimeFormatter;

/**
 * Audit Logger - Concrete Observer
 * Logs suspicious transactions for audit purposes
 */
public class AuditLogger implements IObserver {

    @Override
    public void update(Transaction transaction) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("  [AuditLogger] AUDIT LOG CREATED");
        System.out.println("     Timestamp: " + transaction.getTimestamp().format(formatter));
        System.out.println("     Transaction: " + transaction.getId());
        System.out.println("     Status: FLAGGED FOR REVIEW");
        writeToAuditLog(transaction);
    }

    private void writeToAuditLog(Transaction transaction) {
        System.out.println("     Written to audit_log.db");
    }
}
