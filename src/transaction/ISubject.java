package transaction;

import model.Transaction;

/**
 * Subject interface for Observer Pattern
 * Defines contract for observable objects
 */
public interface ISubject {
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers(Transaction transaction);
}
