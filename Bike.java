public class Bike extends Vehicle {
    private final int engineCapacityCC; // Subclass-specific attribute

    public Bike (String vehicleID, String brand, String model, double baseRatePerDay, int engineCapacityCC) {
        super (vehicleID, brand, model, baseRatePerDay); // Call parent constructor
        this.engineCapacityCC = engineCapacityCC;
    }

    public int getEngineCapacityCC() {
        return engineCapacityCC;
    }

    @Override
    // Specific calculation: base + (CC * 0.5 * days)
    public double calculateRentalCost (int days) {
        return getBaseRatePerDay() * days + (engineCapacityCC * 0.5 * days);
    }

    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent display logic
        System.out.println ("Type: Bike, Engine CC: " + engineCapacityCC);
    }
}
