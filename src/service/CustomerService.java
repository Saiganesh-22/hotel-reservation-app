package service;

import model.Customer;
import java.util.*;

public class CustomerService {
    private static final CustomerService instance = new CustomerService();
    private Map<String, Customer> customers = new HashMap<>();

    public void addCustomer(String email, String firstName, String lastName) {
        Customer customer = new Customer(firstName, lastName, email);
        customers.put(email, customer);
    }

    public Customer getCustomer(String customerEmail) {
        return customers.get(customerEmail);
    }

    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    // Singleton
    private CustomerService() {}

    public static CustomerService getInstance() {
        return instance;
    }


}
