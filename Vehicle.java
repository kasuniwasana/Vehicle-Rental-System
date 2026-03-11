public abstract class Vehicle {
    // Encapsulated Fields
    private final String vehicleID;
    private final String brand;
    private final String model;
    private final double baseRatePerDay;
    private boolean isAvailable;

    // Parameterized constructor to initialize common attributes
    public Vehicle (String vehicleID, String brand, String model, double baseRatePerDay) {
        this.vehicleID = vehicleID;
        this.brand = brand;
        this.model = model;
        this.baseRatePerDay = baseRatePerDay;
        this.isAvailable = true; // Default state is available
    }

    // Getter Methods
    public String getVehicleID() {
        return vehicleID;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public double getBaseRatePerDay() {
        return baseRatePerDay;
    }
    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Display common vehicle information
    public void displayDetails() {
        System.out.println("ID: "+ vehicleID +
                ", Brand: " + brand +
                ", Model: " + model +
                ", Base Rate: " + baseRatePerDay +
                ", Available: " + isAvailable);
    }

    // Logic to update availability status during rental
    public void rentVehicle() {
        if (isAvailable) {
            isAvailable = false;
        } else {
            System.out.println("Vehicle is already rented!");
        }
    }

    // Logic to update status when vehicle is returned
    public void returnVehicle() {
        isAvailable = true;
    }

    // Abstract method: Must be implemented by subclasses to provide custom pricing
    public abstract double calculateRentalCost (int days);
}
