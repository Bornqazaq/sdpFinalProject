package transaction;

import model.Transaction;
import java.time.format.DateTimeFormatter;

/**
 * Logging Decorator - adds logging functionality
 * Demonstrates Decorator Pattern
 */
public class LoggingDecorator extends TransactionProcessorDecorator {

    public LoggingDecorator(ITransactionProcessor processor) {
        super(processor);
    }

    @Override
    public void process(Transaction transaction) {
        logBefore(transaction);
        super.process(transaction);
        logAfter(transaction);
    }

    private void logBefore(Transaction transaction) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("  [LoggingDecorator] " + transaction.getTimestamp().format(formatter) +
                         " - Processing transaction: " + transaction.getId());
    }

    private void logAfter(Transaction transaction) {
        System.out.println("  [LoggingDecorator] Transaction " + transaction.getId() +
                         " completed with status: " + transaction.getStatus());
    }
}
