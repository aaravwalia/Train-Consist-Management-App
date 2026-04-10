import java.util.HashSet;
import java.util.Set;

/**
 * UC3: Track Unique Bogie IDs (Set – HashSet)
 * Demonstrates how to enforce uniqueness in the railway system.
 */
public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC3) ===");

        // 1. Initialize a HashSet to store unique Bogie IDs
        // HashSet does not allow duplicates and does not guarantee insertion order.
        Set<String> bogieIDs = new HashSet<>();

        // 2. Adding Bogie IDs
        System.out.println("Status: Registering Bogie IDs in the system...");
        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG103");

        // 3. Intentionally adding a duplicate ID
        // In a List, this would create a problem. In a Set, this is ignored.
        System.out.println("Alert: Attempting to add duplicate ID [BG101]...");
        boolean isAdded = bogieIDs.add("BG101");

        if (!isAdded) {
            System.out.println("System Notification: Duplicate ID detected. Entry rejected.");
        }

        // 4. Display the Final Set of Unique IDs
        System.out.println("\n--- Registered Unique Bogie IDs ---");
        System.out.println("Total Unique IDs: " + bogieIDs.size());
        System.out.println("Bogie ID List: " + bogieIDs);

        /* * Note: You might notice the IDs appear in a different order
         * than they were added. This is the "Unordered Storage"
         * characteristic of HashSet.
         */
    }
}