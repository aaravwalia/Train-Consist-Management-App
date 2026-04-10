import java.util.ArrayList;
import java.util.List;

/**
 * UC2: Add Passenger Bogies to Train (ArrayList Operations)
 * This use case demonstrates CRUD operations on the train consist.
 */
public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC2) ===");

        // 1. Initialize the dynamic list for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // 2. Add Passenger Bogies (Create)
        // ArrayList preserves the order: Sleeper will be index 0, First Class index 2.
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Status: Bogies attached to the engine.");
        System.out.println("Current Consist: " + passengerBogies);

        // 3. Remove a Bogie (Delete)
        // Simulating detaching a bogie for maintenance or route change
        String removedBogie = "AC Chair";
        passengerBogies.remove(removedBogie);
        System.out.println("\nStatus: Detaching [" + removedBogie + "]...");
        System.out.println("Updated Consist: " + passengerBogies);

        // 4. Check for Existence (Read/Search)
        // Checking if a specific bogie is still part of the train
        String searchBogie = "Sleeper";
        System.out.print("Checking availability of [" + searchBogie + "]: ");

        if (passengerBogies.contains(searchBogie)) {
            System.out.println("Found! Ready for boarding.");
        } else {
            System.out.println("Not Found. Please check the yard.");
        }

        // 5. Final Summary
        System.out.println("\nFinal Bogie Count: " + passengerBogies.size());
        System.out.println("Final Train State: " + passengerBogies);
    }
}