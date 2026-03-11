import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RentalApp {
    // Shared list for polymorphism; final signals the reference doesn't change
    private static final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static double totalRentalIncome = 0;
    private static final String FILE_NAME = "Vehicle_Data.txt"; // Target for File Handling

    public static void main (String[]args) {
        loadData(); /* Load data automatically when the program starts.
        * This method reads the persistent text file, parses each line,
        * and reconstructs the Vehicle objects into ArrayList.
        */

        Scanner sc = new Scanner(System.in);
        int choice;

        do { // Menu-driven CLI
            System.out.println("\n -- Vehicle Rental System --");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. Search Vehicle by ID");
            System.out.println("6. View Total Rental Income");
            System.out.println("7. Remove Vehicle");
            System.out.println("8. Exit");

            try {
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("ID of vehicle: ");
                        String vehicleID = sc.nextLine();
                        boolean alreadyExists = false;

                        for (Vehicle v : vehicles) {
                            if (v.getVehicleID().equals(vehicleID)) {
                                System.out.println("Error: ID is already exists!");
                                alreadyExists = true;
                                break;
                            }
                        }

                        if (alreadyExists) {
                            break;
                        }

                        System.out.print("Type of vehicle (1-Car / 2-Bike / 3-Van): ");
                        int type = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Model: ");
                        String model = sc.nextLine();

                        System.out.print("Base Rate: ");
                        double baseRentPerDay = sc.nextDouble();

                        if (type == 1) {
                            System.out.print("Number of Seats: ");
                            int numberOfSeats = sc.nextInt();
                            vehicles.add(new Car(vehicleID, brand, model, baseRentPerDay, numberOfSeats));

                        } else if (type == 2) {
                            System.out.print("Engine CC: ");
                            int engineCapacityCC = sc.nextInt();
                            vehicles.add(new Bike(vehicleID, brand, model, baseRentPerDay, engineCapacityCC));

                        } else if (type == 3) {
                            System.out.print("Cargo Capacity: ");
                            double cargoCapacityKg = sc.nextDouble();
                            vehicles.add(new Van(vehicleID, brand, model, baseRentPerDay, cargoCapacityKg));

                        } else {
                            System.out.println("Invalid Vehicle Type! Please enter 1, 2 or 3.");
                            break;
                        }
                        Vehicle lastAdded = vehicles.get(vehicles.size()-1);
                        System.out.println("Successfully Added " + lastAdded.getBrand() + " " + lastAdded.getModel());
                        saveData(); // Update the file after a new vehicle is successfully added to the ArrayList
                        break;

                    case 2:
                        for (Vehicle v : vehicles) {
                            v.displayDetails();
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        String VehicleID = sc.nextLine();
                        boolean foundRent = false;

                        for (Vehicle v : vehicles) {
                            if (v.getVehicleID().equals(VehicleID)) {
                                if (!v.isAvailable()) {
                                    System.out.println("Vehicle is already rented!");
                                    break;
                                }

                                System.out.print("Enter Number of Days: ");
                                int days = sc.nextInt();

                                if (days <= 0) {
                                    System.out.println("Days must be greater than 0.");
                                    break;
                                } else {
                                    double cost = v.calculateRentalCost(days);
                                    totalRentalIncome += cost;
                                    v.rentVehicle();
                                    v.setAvailable(false);
                                    System.out.println("Total Rental Cost: " + cost);
                                }
                                foundRent = true;
                                break;
                            }
                        }
                        if (!foundRent) System.out.println("Vehicle not found!");
                        saveData(); /* Update the file to reflect the new 'totalRentalIncome'
                        * and change the specific vehicle's 'isAvailable' status to false */
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        String vehicleId = sc.nextLine();
                        boolean found = false;

                        for (Vehicle v : vehicles) {
                            if (v.getVehicleID().equals(vehicleId)) {
                                v.returnVehicle();
                                found = true;
                                System.out.println("Vehicle Returned!");
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Vehicle not found!");
                        }
                        saveData(); /* Update the file to reset the vehicle's
                        'isAvailable' status back to true */
                        break;

                    case 5:
                        System.out.print("Enter ID: ");
                        String v_ID = sc.nextLine();
                        boolean foundVehicle = false;

                        for (Vehicle v : vehicles) {
                            if (v.getVehicleID().equals(v_ID)) {
                                v.displayDetails();
                                foundVehicle = true;
                                break;
                            }
                        }
                        if (!foundVehicle) {
                            System.out.println("Vehicle not found!");
                        }
                        break;

                    case 6:
                        System.out.println("Total Rental Income: " + totalRentalIncome);
                        break;

                    case 7:
                        System.out.print("Enter ID: ");
                        String idToRemove = sc.nextLine();

                        // Attempt to remove the vehicle from the ArrayList
                        boolean removed = vehicles.removeIf(v -> v.getVehicleID().equals(idToRemove));

                        if (removed) {
                            System.out.println("Vehicle " + idToRemove + " removed successfully!");
                            saveData(); // Overwrite the file with the remaining vehicles
                        } else {
                            System.out.println("Error: Vehicle ID not found!");
                        }
                        break;

                    case 8:
                        System.out.println("Data Saved. Exited!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid Input!");
                sc.nextLine();
                choice = 0;

            }
            // Use flags (foundRent, foundReturn) to ensure correct error messaging
        } while (choice != 8);
    }

    // Task 5.1 Writes list data and income into a comma-separated text file
    private static void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            writer.println(totalRentalIncome);
            for (Vehicle v : vehicles) {
                // Determine subclass type for appropriate saving
                String type = v instanceof Car ? "Car" : v instanceof Bike ? "Bike" : "Van";
                String extra = "";

                // Casting to access specific subclass attributes
                if (v instanceof Car) extra = String.valueOf(((Car)v).getNumberOfSeats());
                else if (v instanceof Bike) extra = String.valueOf(((Bike)v).getEngineCapacityCC());
                else if (v instanceof Van) extra = String.valueOf(((Van)v).getCargoCapacityKg());

                writer.println(type + "," + v.getVehicleID() + "," + v.getBrand() + "," +
                        v.getModel() + "," + v.getBaseRatePerDay() + "," +
                        v.isAvailable() + "," + extra);
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadData() {
        File file = new File(FILE_NAME); // Create a file object to check if the data file exists
        if (!file.exists()) return; // If the file doesn't exist (e.g. First time running), exit the method gracefully

        // Use try-with-resources to ensure the Scanner is closed automatically
        try (Scanner fileScanner = new Scanner(file)) {
            // The first line of our file format stores the totalRentalIncome
            if (fileScanner.hasNextLine()) {
                totalRentalIncome = Double.parseDouble(fileScanner.nextLine());
            }
            // Read the remaining lines, each representing a single Vehicle object
            while (fileScanner.hasNextLine()) {
                // Split the comma-separated line into an array of strings
                String[] parts = fileScanner.nextLine().split(",");
                // Map the array indices to the corresponding attributes
                String type = parts[0];
                String vehicleID = parts[1];
                String brand = parts[2];
                String model = parts[3];
                double baseRatePerDay = Double.parseDouble(parts[4]);
                boolean available = Boolean.parseBoolean(parts[5]);

                // Declare a generic Vehicle reference for Polymorphism
                Vehicle v;
                // Reconstruct the specific subclass based on the "type" tag saved in parts[0]
                if (type.equals("Car")) {
                    // Index 6 contains the subclass-specific attribute (numberOfSeats)
                    v = new Car(vehicleID, brand, model, baseRatePerDay, Integer.parseInt(parts[6]));
                } else if (type.equals("Bike")) {
                    // Index 6 contains engineCapacityCC
                    v = new Bike(vehicleID, brand, model, baseRatePerDay, Integer.parseInt(parts[6]));
                } else {
                    // Index 6 contains cargoCapacityKg
                    v = new Van (vehicleID, brand, model, baseRatePerDay, Double.parseDouble(parts[6]));
                }

                v.setAvailable(available); // Update the availability status to match the saved state
                vehicles.add(v); // Add the reconstructed object to the central ArrayList
            }
        } catch (Exception e) {
            // Basic error handling for file reading or parsing issues
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
