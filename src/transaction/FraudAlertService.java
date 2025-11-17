package transaction;

import model.Transaction;

/**
 * Fraud Alert Service - Concrete Observer
 * Alerts fraud department about suspicious transactions
 * Follows Single Responsibility Principle - only handles fraud alerts
 */
public class FraudAlertService implements IObserver {

    @Override
    public void update(Transaction transaction) {
        System.out.println("  [FraudAlertService] ALERT SENT to Fraud Department");
        System.out.println("     Transaction ID: " + transaction.getId());
        System.out.println("     Amount: $" + transaction.getAmount());
        System.out.println("     Country: " + transaction.getCountry());
        sendEmailAlert(transaction);
    }

    private void sendEmailAlert(Transaction transaction) {
        System.out.println("     Email sent to fraud@bank.kz");
    }
}
