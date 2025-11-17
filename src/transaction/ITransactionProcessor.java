package transaction;

import model.Transaction;

/**
 * Interface for transaction processing (Decorator Pattern)
 * Follows Interface Segregation Principle (ISP)
 */
public interface ITransactionProcessor {
    void process(Transaction transaction);
}
