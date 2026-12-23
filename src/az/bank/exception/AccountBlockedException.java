package az.bank.exception;

import az.bank.model.enums.AccountStatus;

public class AccountBlockedException extends BankException {
    public AccountBlockedException(String accountNumber, AccountStatus status) {
        super("Hesab aktiv deyil: " + accountNumber + " (status: " + status + ")");
    }
}
