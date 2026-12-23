package az.bank.exception;

public class AccountNotFoundException extends BankException {
    public AccountNotFoundException(String accountNumber) {
        super("Hesab tapılmadı: " + accountNumber);
    }
}
