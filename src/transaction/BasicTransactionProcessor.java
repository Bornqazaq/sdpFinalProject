package transaction;

import model.Transaction;

/**
 * Base Transaction Processor implementation
 * Follows Single Responsibility Principle - basic transaction processing only
 */
public class BasicTransactionProcessor implements ITransactionProcessor {

    @Override
    public void process(Transaction transaction) {
        transaction.setStatus(Transaction.TransactionStatus.PROCESSED);
        System.out.println("  [BasicProcessor] Transaction processed: " + transaction.getId());
    }
}
