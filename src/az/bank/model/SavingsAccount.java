package az.bank.model;

import az.bank.model.enums.AccountType;

public class SavingsAccount extends Account implements InterestBearing {
    public static final double INTEREST_RATE = 0.05;
    public static final double MIN_BALANCE = 10;

    public SavingsAccount(String accountNumber, Customer owner) {
        super(accountNumber, owner);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= MIN_BALANCE;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }

    @Override
    public double calculateInterest() {
        double monthly = getBalance() * INTEREST_RATE / 12;
        return Math.round(monthly * 100) / 100.0;
    }
}
