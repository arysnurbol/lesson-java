package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CustomerListTest {

    @Test
    void findsFirstCustomer() {
        CustomerList customers = new CustomerList();
        customers.add(new Customer(1L, "Асан"));

        Customer found = customers.findById(1L);

        assertThat(found).isEqualTo(new Customer(1L, "Асан"));
    }

    @Test
    void findsCustomerWithBigId() {
        CustomerList customers = new CustomerList();
        customers.add(new Customer(1000L, "Дана"));

        Customer found = customers.findById(1000L);

        assertThat(found).isEqualTo(new Customer(1000L, "Дана"));
    }
}