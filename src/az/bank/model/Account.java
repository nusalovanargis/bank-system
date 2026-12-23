package az.bank.model;

import az.bank.model.enums.AccountStatus;
import az.bank.model.enums.AccountType;

public abstract class Account {
    private final String accountNumber;
    private final Customer owner;
    private double balance;
    private AccountStatus status;

    public Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0;
        this.status = AccountStatus.ACTIVE;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public void deposit(double amount) {
        balance = Math.round((balance + amount) * 100) / 100.0;
    }

    public void withdraw(double amount) {
        balance = Math.round((balance - amount) * 100) / 100.0;
    }

    public abstract boolean canWithdraw(double amount);

    public abstract AccountType getType();

    @Override
    public String toString() {
        return getType().getLabel() + " hesab{nömrə=" + accountNumber
                + ", sahib=" + owner.getFullName()
                + ", balans=" + String.format("%.2f", balance) + " AZN"
                + ", status=" + status + "}";
    }
}
