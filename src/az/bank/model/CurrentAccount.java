package az.bank.model;

import az.bank.model.enums.AccountType;

public class CurrentAccount extends Account {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, Customer owner, double overdraftLimit) {
        super(accountNumber, owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= -overdraftLimit;
    }

    @Override
    public AccountType getType() {
        return AccountType.CURRENT;
    }

    @Override
    public String toString() {
        return super.toString() + " [overdraft limiti=" + String.format("%.2f", overdraftLimit) + " AZN]";
    }
}

