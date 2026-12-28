package learn.shop;

import java.util.ArrayList;
import java.util.List;

public class CustomerList {

    private final List<Customer> customers = new ArrayList<>();

    public void add(Customer customer) {
        customers.add(customer);
    }

    public Customer findById(Long id) {
        for (Customer customer : customers) {
            if (customer.id().equals(id)) {
                return customer;
            }
        }
        return null;
    }
}
