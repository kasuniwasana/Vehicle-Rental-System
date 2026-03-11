public class Van extends Vehicle {
    private final double cargoCapacityKg; // Subclass-specific attribute

    public Van (String vehicleID, String brand, String model, double baseRatePerDay, double cargoCapacityKg) {
        super (vehicleID, brand, model, baseRatePerDay); // Call parent constructor
        this.cargoCapacityKg = cargoCapacityKg;
    }

    public double getCargoCapacityKg() {
        return cargoCapacityKg;
    }

    @Override
    // Specific calculation: base + (Cargo Capacity * 0.2 * days)
    public double calculateRentalCost (int days) {
        return getBaseRatePerDay() * days + (cargoCapacityKg * 0.2 * days);
    }

    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent display logic
        System.out.println("Type: Van, Cargo Capacity: " + cargoCapacityKg);
    }
}
