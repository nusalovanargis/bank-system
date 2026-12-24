import az.bank.controller.BankController;
import az.bank.repository.AccountRepository;
import az.bank.repository.CustomerRepository;
import az.bank.repository.TransactionRepository;
import az.bank.service.AccountService;
import az.bank.service.CustomerService;
import az.bank.service.TransactionService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CustomerRepository customerRepo = new CustomerRepository();
        AccountRepository accountRepo = new AccountRepository();
        TransactionRepository transactionRepo = new TransactionRepository();

        CustomerService customerService = new CustomerService(customerRepo);
        AccountService accountService = new AccountService(accountRepo, customerService);
        TransactionService transactionService = new TransactionService(accountService, transactionRepo);

        BankController controller = new BankController(customerService, accountService, transactionService);
        controller.start();
    }
}