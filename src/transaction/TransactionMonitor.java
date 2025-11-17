package transaction;

import model.Transaction;
import java.util.ArrayList;
import java.util.List;

/**
 * Transaction Monitor - Subject in Observer Pattern
 * Monitors transactions and notifies observers of suspicious activity
 * Follows Single Responsibility Principle - only monitors and notifies
 */
public class TransactionMonitor implements ISubject {
    private final List<IObserver> observers;
    private static final double SUSPICIOUS_AMOUNT_THRESHOLD = 10000.0;
    private static final List<String> RESTRICTED_COUNTRIES = List.of(
        "North Korea", "Iran", "Syria"
    );

    public TransactionMonitor() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void addObserver(IObserver observer) {
        observers.add(observer);
        System.out.println("  Observer registered: " + observer.getClass().getSimpleName());
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
        System.out.println("  Observer removed: " + observer.getClass().getSimpleName());
    }

    @Override
    public void notifyObservers(Transaction transaction) {
        for (IObserver observer : observers) {
            observer.update(transaction);
        }
    }

    public void checkTransaction(Transaction transaction) {
        boolean isSuspicious = false;

        if (transaction.getAmount() > SUSPICIOUS_AMOUNT_THRESHOLD) {
            System.out.println("  WARNING [Monitor] High amount detected: $" + transaction.getAmount());
            isSuspicious = true;
        }

        if (RESTRICTED_COUNTRIES.contains(transaction.getCountry())) {
            System.out.println("  WARNING [Monitor] Restricted country detected: " + transaction.getCountry());
            isSuspicious = true;
        }

        if (isSuspicious) {
            transaction.setStatus(Transaction.TransactionStatus.SUSPICIOUS);
            System.out.println("  ALERT [Monitor] SUSPICIOUS TRANSACTION DETECTED - Notifying observers...");
            notifyObservers(transaction);
        } else {
            System.out.println("  [Monitor] Transaction appears normal");
        }
    }
}
