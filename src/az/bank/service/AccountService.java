package az.bank.service;

import az.bank.exception.AccountNotFoundException;
import az.bank.exception.BankException;
import az.bank.model.Account;
import az.bank.model.CurrentAccount;
import az.bank.model.Customer;
import az.bank.model.SavingsAccount;
import az.bank.model.enums.AccountStatus;
import az.bank.model.enums.AccountType;
import az.bank.repository.AccountRepository;
import az.bank.util.IdGenerator;

import java.util.ArrayList;

public class AccountService {
    private static final double DEFAULT_OVERDRAFT_LIMIT = 500;

    private final AccountRepository accountRepository;
    private final CustomerService customerService;

    public AccountService(AccountRepository accountRepository, CustomerService customerService) {
        this.accountRepository = accountRepository;
        this.customerService = customerService;
    }

    public Account openAccount(int customerId, AccountType type) {
        Customer owner = customerService.getById(customerId);

        String number = IdGenerator.generateAccountNumber();
        while (accountRepository.findByAccountNumber(number) != null) {
            number = IdGenerator.generateAccountNumber();
        }

        Account account;
        switch (type) {
            case SAVINGS:
                account = new SavingsAccount(number, owner);
                break;
            case CURRENT:
                account = new CurrentAccount(number, owner, DEFAULT_OVERDRAFT_LIMIT);
                break;
            default:
                throw new BankException("Naməlum hesab növü.");
        }
        accountRepository.save(account);
        return account;
    }

    public Account getByNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException(accountNumber);
        }
        return account;
    }

    public ArrayList<Account> getCustomerAccounts(int customerId) {
        customerService.getById(customerId); // müştəri yoxdursa exception atılır
        return accountRepository.findByCustomerId(customerId);
    }

    public ArrayList<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public void blockAccount(String accountNumber) {
        Account account = getByNumber(accountNumber);
        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Bağlanmış hesabın statusunu dəyişmək olmaz.");
        }
        if (account.getStatus() == AccountStatus.BLOCKED) {
            throw new BankException("Hesab artıq bloklanıb.");
        }
        account.setStatus(AccountStatus.BLOCKED);
    }

    public void unblockAccount(String accountNumber) {
        Account account = getByNumber(accountNumber);
        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Bağlanmış hesabın statusunu dəyişmək olmaz.");
        }
        if (account.getStatus() == AccountStatus.ACTIVE) {
            throw new BankException("Hesab artıq aktivdir.");
        }
        account.setStatus(AccountStatus.ACTIVE);
    }

    public double getTotalBalance(int customerId) {
        double total = 0;
        for (Account account : getCustomerAccounts(customerId)) {
            total += account.getBalance();
        }
        return Math.round(total * 100) / 100.0;
    }
}
