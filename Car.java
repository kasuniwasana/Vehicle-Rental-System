public class Car extends Vehicle {
    private final int numberOfSeats; // Subclass-specific attribute

    public Car (String vehicleID, String brand, String model, double baseRatePerDay, int numberOfSeats) {
        super (vehicleID, brand, model, baseRatePerDay); // Call parent constructor
        this.numberOfSeats = numberOfSeats;
    }

    public int getNumberOfSeats(){
        return numberOfSeats;
    }

    @Override
    // Specific Calculation: base + (seats * 200 *  days)
    public double calculateRentalCost(int days)  {
        return getBaseRatePerDay() * days + (numberOfSeats * 200 * days);
    }

    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent display logic
        System.out.println("Type: Car, Seats: " + numberOfSeats);
    }
}
