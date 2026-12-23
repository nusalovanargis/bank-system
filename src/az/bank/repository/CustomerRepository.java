package az.bank.repository;

import az.bank.model.Customer;

import java.util.ArrayList;

public class CustomerRepository {
    private final ArrayList<Customer> customers = new ArrayList<>();

    public void save(Customer customer) {
        customers.add(customer);
    }

    public Customer findById(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Customer findByFinCode(String finCode) {
        for (Customer c : customers) {
            if (c.getFinCode().equalsIgnoreCase(finCode)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Customer> findAll() {
        return customers;
    }
}
