package transaction;

import model.Transaction;

/**
 * Validation Decorator - adds validation before processing
 * Demonstrates Decorator Pattern with validation responsibility
 */
public class ValidationDecorator extends TransactionProcessorDecorator {

    public ValidationDecorator(ITransactionProcessor processor) {
        super(processor);
    }

    @Override
    public void process(Transaction transaction) {
        if (validate(transaction)) {
            System.out.println("  [ValidationDecorator] Transaction validated successfully");
            super.process(transaction);
        } else {
            System.out.println("  [ValidationDecorator] Transaction validation failed");
            transaction.setStatus(Transaction.TransactionStatus.BLOCKED);
        }
    }

    private boolean validate(Transaction transaction) {
        // Basic validation rules
        if (transaction.getAmount() <= 0) {
            System.out.println("  WARNING: Invalid amount: must be positive");
            return false;
        }
        if (transaction.getSenderId() == null || transaction.getSenderId().isEmpty()) {
            System.out.println("  WARNING: Invalid sender ID");
            return false;
        }
        if (transaction.getReceiverId() == null || transaction.getReceiverId().isEmpty()) {
            System.out.println("  WARNING: Invalid receiver ID");
            return false;
        }
        return true;
    }
}
