package az.bank.repository;

import az.bank.model.Transaction;

import java.util.LinkedList;

public class TransactionRepository {
    private final LinkedList<Transaction> transactions = new LinkedList<>();

    public void save(Transaction transaction) {
        transactions.addFirst(transaction);
    }

    public LinkedList<Transaction> findByAccountNumber(String accountNumber) {
        LinkedList<Transaction> result = new LinkedList<>();
        for (Transaction t : transactions) {
            boolean isFrom = t.getFromAccount() != null
                    && t.getFromAccount().equalsIgnoreCase(accountNumber);
            boolean isTo = t.getToAccount() != null
                    && t.getToAccount().equalsIgnoreCase(accountNumber);
            if (isFrom || isTo) {
                result.add(t);
            }
        }
        return result;
    }
}
