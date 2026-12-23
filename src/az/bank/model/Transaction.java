package az.bank.model;

import az.bank.model.enums.TransactionType;

public class Transaction {
    private int id;
    private TransactionType type;
    private double amount;
    private String fromAccount;
    private String toAccount;
    private String description;

    public Transaction(int id, TransactionType type, double amount,
                       String fromAccount, String toAccount, String description) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Əməliyyat{id=" + id + ", növ=" + type
                + ", məbləğ=" + String.format("%.2f", amount) + " AZN"
                + ", kimdən=" + fromAccount + ", kimə=" + toAccount
                + ", izah='" + description + "'}";
    }
}
