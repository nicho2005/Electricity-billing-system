public class Main {
    public static void main(String[] args) {
        
        BillingSystem system = new BillingSystem();

    
        system.addCustomer(new Customer("C001", "Kwame Mensah", "MTR-1001", 1000, 1200, 0.50));
        system.addCustomer(new Customer("C002", "Ama Owusu",    "MTR-1002", 500,  650,  0.60));
        system.addCustomer(new Customer("C003", "Kofi Boateng", "MTR-1003", 2000, 2300, 0.55));
        system.addCustomer(new Customer("C004", "Esi Adjei",    "MTR-1004", 750,  800,  0.70));

        
        System.out.println("===== INITIAL CUSTOMER INFORMATION =====");
        system.displayAllBills();

        
        System.out.println("\n===== UPDATING METER READINGS =====");
        System.out.println("C001 -> 1350: " + (system.updateCustomerReading("C001", 1350) ? "Updated" : "Rejected"));
        System.out.println("C002 -> 800:  " + (system.updateCustomerReading("C002", 800)  ? "Updated" : "Rejected"));
        System.out.println("C003 -> 2500: " + (system.updateCustomerReading("C003", 2500) ? "Updated" : "Rejected"));

        
        System.out.println("\n===== INVALID READING ATTEMPT =====");
        boolean ok = system.updateCustomerReading("C001", 1000);
        System.out.println("C001 -> 1000 (lower than current 1350): " + (ok ? "Updated" : "Rejected"));

        
        System.out.println("\n===== INVALID RATE ATTEMPTS =====");
        Customer c = system.findCustomer("C002");
        try {
            c.setRatePerUnit(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Setting rate to 0 failed: " + e.getMessage());
        }
        try {
            c.setRatePerUnit(-0.25);
        } catch (IllegalArgumentException e) {
            System.out.println("Setting rate to -0.25 failed: " + e.getMessage());
        }

        
        System.out.println("\n===== DUPLICATE REGISTRATION ATTEMPTS =====");
        try {
            system.addCustomer(new Customer("C001", "Yaw Darko", "MTR-2001", 0, 10, 0.50));
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate ID rejected: " + e.getMessage());
        }
        try {
            system.addCustomer(new Customer("C005", "Yaw Darko", "MTR-1002", 0, 10, 0.50));
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate meter rejected: " + e.getMessage());
        }

        
        System.out.println("\n===== BILL FOR CUSTOMER C003 =====");
        system.displayCustomerBill("C003");

        
        System.out.println("\n===== ALL CUSTOMER BILLS =====");
        system.displayAllBills();

        
        System.out.printf("%nTOTAL EXPECTED REVENUE: %.2f%n", system.calculateTotalRevenue());
    }
}