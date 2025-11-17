package transaction;

import model.Transaction;

/**
 * Observer interface for Observer Pattern
 * Follows Dependency Inversion Principle (DIP) - depend on abstractions
 */
public interface IObserver {
    void update(Transaction transaction);
}
