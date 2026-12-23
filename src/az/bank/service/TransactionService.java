package az.bank.service;

import az.bank.exception.AccountBlockedException;
import az.bank.exception.BankException;
import az.bank.exception.InsufficientFundsException;
import az.bank.exception.InvalidAmountException;
import az.bank.model.Account;
import az.bank.model.InterestBearing;
import az.bank.model.Transaction;
import az.bank.model.enums.AccountStatus;
import az.bank.model.enums.TransactionType;
import az.bank.repository.TransactionRepository;
import az.bank.util.IdGenerator;

import java.util.LinkedList;

public class TransactionService {
    private static final double MAX_AMOUNT = 10000;
    private static final double COMMISSION_RATE = 0.01;
    private static final double MIN_COMMISSION = 0.50;

    private final AccountService accountService;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountService accountService, TransactionRepository transactionRepository) {
        this.accountService = accountService;
        this.transactionRepository = transactionRepository;
    }

    private void validateAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new InvalidAmountException("Məbləğ 0-dan böyük olmalıdır.");
        }
        if (amount > MAX_AMOUNT) {
            throw new InvalidAmountException("Bir əməliyyatda maksimum "
                    + String.format("%.2f", MAX_AMOUNT) + " AZN köçürmək olar.");
        }
    }

    private void checkActive(Account account) {
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new AccountBlockedException(account.getAccountNumber(), account.getStatus());
        }
    }

    public Transaction deposit(String accountNumber, double amount) {
        validateAmount(amount);
        Account account = accountService.getByNumber(accountNumber);
        checkActive(account);

        account.deposit(amount);
        Transaction t = new Transaction(IdGenerator.nextTransactionId(), TransactionType.DEPOSIT,
                amount, null, account.getAccountNumber(), "Pul yatırma");
        transactionRepository.save(t);
        return t;
    }

    public Transaction withdraw(String accountNumber, double amount) {
        validateAmount(amount);
        Account account = accountService.getByNumber(accountNumber);
        checkActive(account);

        if (!account.canWithdraw(amount)) {
            throw new InsufficientFundsException(account.getBalance(), amount);
        }
        account.withdraw(amount);
        Transaction t = new Transaction(IdGenerator.nextTransactionId(), TransactionType.WITHDRAW,
                amount, account.getAccountNumber(), null, "Pul çıxarma");
        transactionRepository.save(t);
        return t;
    }

    public double calculateCommission(String from, String to, double amount) {
        Account source = accountService.getByNumber(from);
        Account target = accountService.getByNumber(to);
        if (source.getOwner().getId() == target.getOwner().getId()) {
            return 0;
        }
        double commission = Math.max(amount * COMMISSION_RATE, MIN_COMMISSION);
        return Math.round(commission * 100) / 100.0;
    }

    public Transaction transfer(String from, String to, double amount) {
        validateAmount(amount);
        if (from.equalsIgnoreCase(to)) {
            throw new BankException("Hesab özünə köçürmə edə bilməz.");
        }
        Account source = accountService.getByNumber(from);
        Account target = accountService.getByNumber(to);
        checkActive(source);
        checkActive(target);

        double commission = calculateCommission(from, to, amount);
        double totalDebit = amount + commission;
        if (!source.canWithdraw(totalDebit)) {
            throw new InsufficientFundsException(source.getBalance(), totalDebit);
        }

        source.withdraw(totalDebit);
        target.deposit(amount);

        String description = commission > 0
                ? "Komissiya: " + String.format("%.2f", commission) + " AZN"
                : "Komissiya yoxdur";
        Transaction t = new Transaction(IdGenerator.nextTransactionId(), TransactionType.TRANSFER,
                amount, source.getAccountNumber(), target.getAccountNumber(), description);
        transactionRepository.save(t);
        return t;
    }

    public int applyInterest() {
        int count = 0;
        for (Account account : accountService.getAllAccounts()) {
            if (account instanceof InterestBearing && account.getStatus() == AccountStatus.ACTIVE) {
                double interest = ((InterestBearing) account).calculateInterest();
                if (interest > 0) {
                    account.deposit(interest);
                    Transaction t = new Transaction(IdGenerator.nextTransactionId(),
                            TransactionType.INTEREST, interest, null,
                            account.getAccountNumber(), "Aylıq faiz");
                    transactionRepository.save(t);
                    count++;
                }
            }
        }
        return count;
    }

    public LinkedList<Transaction> getHistory(String accountNumber) {
        Account account = accountService.getByNumber(accountNumber);
        return transactionRepository.findByAccountNumber(account.getAccountNumber());
    }
}
