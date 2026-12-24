package az.bank.controller;

import az.bank.exception.BankException;
import az.bank.model.Account;
import az.bank.model.Customer;
import az.bank.model.Transaction;
import az.bank.model.enums.AccountType;
import az.bank.service.AccountService;
import az.bank.service.CustomerService;
import az.bank.service.TransactionService;
import az.bank.util.InputHelper;
import az.bank.util.ReceiptPrinter;

import java.util.ArrayList;
import java.util.LinkedList;

public class BankController {
    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankController(CustomerService customerService,
                          AccountService accountService,
                          TransactionService transactionService) {
        this.customerService = customerService;
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputHelper.readInt("Seçiminiz: ");
            switch (choice) {
                case 1:
                    handleRegisterCustomer();
                    break;
                case 2:
                    handleOpenAccount();
                    break;
                case 3:
                    handleDeposit();
                    break;
                case 4:
                    handleWithdraw();
                    break;
                case 5:
                    handleTransfer();
                    break;
                case 6:
                    handleAccountInfo();
                    break;
                case 7:
                    handleCustomerAccounts();
                    break;
                case 8:
                    handleHistory();
                    break;
                case 9:
                    handleBlockUnblock();
                    break;
                case 10:
                    handleInterest();
                    break;
                case 0:
                    running = false;
                    System.out.println("Proqram başa çatdı.");
                    break;
                default:
                    System.out.println("Belə menyu bəndi yoxdur. 0-10 arasında seçim edin.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("========= BANK SİSTEMİ =========");
        System.out.println("1. Müştəri qeydiyyatı");
        System.out.println("2. Hesab açmaq");
        System.out.println("3. Pul yatırmaq");
        System.out.println("4. Pul çıxarmaq");
        System.out.println("5. Köçürmə");
        System.out.println("6. Hesab məlumatı");
        System.out.println("7. Müştərinin hesabları");
        System.out.println("8. Əməliyyat tarixçəsi");
        System.out.println("9. Hesabı bloklamaq / blokdan çıxarmaq");
        System.out.println("10. Aylıq faiz hesabla");
        System.out.println("0. Çıxış");
        System.out.println("================================");
    }

    private void handleRegisterCustomer() {
        try {
            String name = InputHelper.readString("Ad və soyad: ");
            String fin = InputHelper.readString("FİN kod: ");
            String phone = InputHelper.readString("Telefon (+994...): ");
            Customer customer = customerService.register(name, fin, phone);
            System.out.println("Müştəri qeydiyyatdan keçdi. Müştəri ID: " + customer.getId());
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleOpenAccount() {
        try {
            int customerId = InputHelper.readInt("Müştəri ID: ");
            customerService.getById(customerId);
            System.out.println("1. " + AccountType.SAVINGS.getLabel());
            System.out.println("2. " + AccountType.CURRENT.getLabel());
            int typeChoice = InputHelper.readInt("Hesab növü: ");
            AccountType type;
            if (typeChoice == 1) {
                type = AccountType.SAVINGS;
            } else if (typeChoice == 2) {
                type = AccountType.CURRENT;
            } else {
                System.out.println("Yanlış hesab növü. 1 və ya 2 seçin.");
                return;
            }
            Account account = accountService.openAccount(customerId, type);
            System.out.println("Hesab açıldı. Hesab nömrəsi: " + account.getAccountNumber());
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDeposit() {
        try {
            String number = InputHelper.readString("Hesab nömrəsi: ");
            double amount = InputHelper.readDouble("Məbləğ: ");
            Transaction t = transactionService.deposit(number, amount);
            double balance = accountService.getByNumber(number).getBalance();
            System.out.print(ReceiptPrinter.printReceipt(t, balance));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleWithdraw() {
        try {
            String number = InputHelper.readString("Hesab nömrəsi: ");
            double amount = InputHelper.readDouble("Məbləğ: ");
            Transaction t = transactionService.withdraw(number, amount);
            double balance = accountService.getByNumber(number).getBalance();
            System.out.print(ReceiptPrinter.printReceipt(t, balance));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleTransfer() {
        try {
            String from = InputHelper.readString("Göndərən hesab: ");
            String to = InputHelper.readString("Alıcı hesab: ");
            double amount = InputHelper.readDouble("Məbləğ: ");
            Transaction t = transactionService.transfer(from, to, amount);
            double commission = transactionService.calculateCommission(from, to, amount);
            double balance = accountService.getByNumber(from).getBalance();
            if (commission > 0) {
                System.out.println("ℹ Komissiya tutuldu: " + String.format("%.2f", commission) + " AZN");
            }
            System.out.print(ReceiptPrinter.printReceipt(t, balance));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleAccountInfo() {
        try {
            String number = InputHelper.readString("Hesab nömrəsi: ");
            Account account = accountService.getByNumber(number);
            System.out.println("Hesab nömrəsi: " + account.getAccountNumber());
            System.out.println("Növ:           " + account.getType().getLabel());
            System.out.println("Sahib:         " + account.getOwner().getFullName());
            System.out.println("Balans:        " + String.format("%.2f", account.getBalance()) + " AZN");
            System.out.println("Status:        " + account.getStatus());
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleCustomerAccounts() {
        try {
            int customerId = InputHelper.readInt("Müştəri ID: ");
            Customer customer = customerService.getById(customerId);
            ArrayList<Account> accounts = accountService.getCustomerAccounts(customerId);
            System.out.println("Müştəri: " + customer.getFullName());
            if (accounts.isEmpty()) {
                System.out.println("Bu müştərinin hələ hesabı yoxdur.");
                return;
            }
            for (int i = 0; i < accounts.size(); i++) {
                Account a = accounts.get(i);
                System.out.println((i + 1) + ". " + a.getAccountNumber() + " | " + a.getType().getLabel()
                        + " | " + String.format("%.2f", a.getBalance()) + " AZN | " + a.getStatus());
            }
            System.out.println("Ümumi balans: "
                    + String.format("%.2f", accountService.getTotalBalance(customerId)) + " AZN");
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleHistory() {
        try {
            String number = InputHelper.readString("Hesab nömrəsi: ");
            Account account = accountService.getByNumber(number);
            LinkedList<Transaction> history = transactionService.getHistory(number);
            System.out.print(ReceiptPrinter.printStatement(account, history));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleBlockUnblock() {
        try {
            String number = InputHelper.readString("Hesab nömrəsi: ");
            accountService.getByNumber(number);
            System.out.println("1. Blokla");
            System.out.println("2. Blokdan çıxar");
            int choice = InputHelper.readInt("Seçim: ");
            if (choice == 1) {
                accountService.blockAccount(number);
                System.out.println("Hesab bloklandı.");
            } else if (choice == 2) {
                accountService.unblockAccount(number);
                System.out.println("Hesab blokdan çıxarıldı.");
            } else {
                System.out.println("Yanlış seçim. 1 və ya 2 daxil edin.");
            }
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleInterest() {
        try {
            int count = transactionService.applyInterest();
            System.out.println("✅ Aylıq faiz " + count + " əmanət hesabına əlavə olundu.");
        } catch (BankException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}
