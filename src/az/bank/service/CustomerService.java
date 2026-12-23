package az.bank.service;

import az.bank.exception.BankException;
import az.bank.model.Customer;
import az.bank.repository.CustomerRepository;
import az.bank.util.IdGenerator;

public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer register(String fullName, String finCode, String phone) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new BankException("Ad boş ola bilməz.");
        }
        if (finCode == null || finCode.length() != 7) {
            throw new BankException("FİN kod 7 simvol olmalıdır.");
        }
        for (int i = 0; i < finCode.length(); i++) {
            if (!Character.isLetterOrDigit(finCode.charAt(i))) {
                throw new BankException("FİN kod yalnız hərf və rəqəmlərdən ibarət olmalıdır.");
            }
        }
        if (phone == null || !phone.startsWith("+994") || phone.length() != 13) {
            throw new BankException("Telefon +994 ilə başlamalı və 13 simvol olmalıdır. Məsələn: +994501234567");
        }
        for (int i = 1; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new BankException("Telefon nömrəsində + işarəsindən sonra yalnız rəqəmlər olmalıdır.");
            }
        }

        String normalizedFin = finCode.toUpperCase();
        if (customerRepository.findByFinCode(normalizedFin) != null) {
            throw new BankException("Bu FİN kodla müştəri artıq mövcuddur: " + normalizedFin);
        }

        Customer customer = new Customer(IdGenerator.nextCustomerId(),
                fullName.trim(), normalizedFin, phone);
        customerRepository.save(customer);
        return customer;
    }

    public Customer getById(int id) {
        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            throw new BankException("Müştəri tapılmadı. ID: " + id);
        }
        return customer;
    }
}
