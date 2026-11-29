import java.util.ArrayList;
import java.util.List;

public class BillingSystem {
    private List<Customer> customers;

    public BillingSystem() {
        customers = new ArrayList<Customer>();
    }

    public void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customer.getCustomerId())) {
                throw new IllegalArgumentException(
                    "Customer ID already exists: " + customer.getCustomerId());
            }
            if (c.getMeterNumber().equals(customer.getMeterNumber())) {
                throw new IllegalArgumentException(
                    "Meter number already exists: " + customer.getMeterNumber());
            }
        }
        customers.add(customer);
    }

    public Customer findCustomer(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) {
                return c;
            }
        }
        return null;
    }

   public boolean updateCustomerReading(String customerId, double newReading) {
    Customer c = findCustomer(customerId);
    if (c == null) {
        System.out.println("Customer not found: " + customerId);
        return false;
    }
    if (newReading < c.getCurrentReading()) {
        return false;   // invalid reading, rejected
    }
    c.updateMeterReading(newReading);
    return true;
}

    public void displayCustomerBill(String customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) {
            System.out.println("Customer not found: " + customerId);
        } else {
            System.out.println(c.toString());
        }
    }

    public void displayAllBills() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c.toString());
            System.out.println("------------------------------");
        }
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Customer c : customers) {
            total += c.calculateBill();
        }
        return total;
    }
}