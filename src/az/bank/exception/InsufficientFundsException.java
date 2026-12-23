package az.bank.exception;

public class InsufficientFundsException extends BankException {
    public InsufficientFundsException(double balance, double amount) {
        super("Balans kifayət deyil. Balans: " + String.format("%.2f", balance)
                + " AZN, tələb olunan: " + String.format("%.2f", amount) + " AZN");
    }
}
