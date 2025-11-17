package transaction;

import model.Transaction;

/**
 * Abstract Decorator for Transaction Processing
 * Implements Decorator Pattern
 * Follows Open/Closed Principle - can add new decorators without modifying existing code
 */
public abstract class TransactionProcessorDecorator implements ITransactionProcessor {
    protected ITransactionProcessor wrappedProcessor;

    public TransactionProcessorDecorator(ITransactionProcessor processor) {
        this.wrappedProcessor = processor;
    }

    @Override
    public void process(Transaction transaction) {
        wrappedProcessor.process(transaction);
    }
}
