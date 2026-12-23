package az.bank.repository;

import az.bank.model.Account;

import java.util.ArrayList;

public class AccountRepository {
    private final ArrayList<Account> accounts = new ArrayList<>();

    public void save(Account account) {
        accounts.add(account);
    }

    public Account findByAccountNumber(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Account> findByCustomerId(int customerId) {
        ArrayList<Account> result = new ArrayList<>();
        for (Account a : accounts) {
            if (a.getOwner().getId() == customerId) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<Account> findAll() {
        return accounts;
    }
}
