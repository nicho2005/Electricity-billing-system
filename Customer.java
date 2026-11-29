public class Customer {

    
    private String customerId;
    private String customerName;
    private String meterNumber;
    private double previousReading;
    private double currentReading;
    private double ratePerUnit;

    
    public Customer(String customerId, String customerName,
                    String meterNumber, double previousReading,
                    double currentReading, double ratePerUnit) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.meterNumber = meterNumber;

        if (previousReading < 0 || currentReading < previousReading) {
            throw new IllegalArgumentException("Invalid meter readings.");
        }

        this.previousReading = previousReading;
        this.currentReading = currentReading;

        setRatePerUnit(ratePerUnit);
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public double getPreviousReading() {
        return previousReading;
    }

    public double getCurrentReading() {
        return currentReading;
    }

    public double getRatePerUnit() {
        return ratePerUnit;
    }

    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Setter for rate per unit
    public void setRatePerUnit(double ratePerUnit) {
        if (ratePerUnit > 0) {
            this.ratePerUnit = ratePerUnit;
        } else {
            throw new IllegalArgumentException(
                "Rate per unit must be greater than zero."
            );
        }
    }

    
    public void updateMeterReading(double newReading) {

        if (newReading >= currentReading) {

            previousReading = currentReading;
            currentReading = newReading;

            System.out.println("Meter reading updated successfully.");

        } else {

            System.out.println(
                "Invalid reading! New reading cannot be less than current reading."
            );
        }
    }

    
    public double calculateUnitsConsumed() {
        return currentReading - previousReading;
    }

    
    public double calculateBill() {
        return calculateUnitsConsumed() * ratePerUnit;
    }

    
    @Override
    public String toString() {

        return "\nCustomer ID: " + customerId +
               "\nCustomer Name: " + customerName +
               "\nMeter Number: " + meterNumber +
               "\nPrevious Reading: " + previousReading +
               "\nCurrent Reading: " + currentReading +
               "\nUnits Consumed: " + calculateUnitsConsumed() +
               "\nRate Per Unit: GHS " + ratePerUnit +
               "\nTotal Bill: GHS " + calculateBill();
    }
}