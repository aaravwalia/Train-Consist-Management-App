import java.util.LinkedHashSet;
import java.util.Set;

/**
 * UC5: Preserve Insertion Order of Bogies (LinkedHashSet)
 * Demonstrates a collection that enforces uniqueness while
 * maintaining the physical attachment sequence.
 */
public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC5) ===");

        /* * 1. Initialize LinkedHashSet
         * This combination provides O(1) performance (like HashSet)
         * but maintains a doubly-linked list of entries (like LinkedList).
         */
        Set<String> trainFormation = new LinkedHashSet<>();

        // 2. Attach Bogies in a specific physical order
        System.out.println("Status: Attaching bogies in sequence...");
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // 3. Attempt to add a duplicate bogie
        // In a real yard, you can't attach the same physical bogie twice!
        System.out.println("Alert: Attempting to attach duplicate [Sleeper]...");
        boolean isAdded = trainFormation.add("Sleeper");

        if (!isAdded) {
            System.out.println("System Notification: Duplicate attachment blocked for [Sleeper].");
        }

        /* * 4. Display the formation
         * Notice that unlike HashSet, the order here will be EXACTLY
         * as they were added: Engine -> Sleeper -> Cargo -> Guard.
         */
        System.out.println("\n--- Final Train Formation (Ordered & Unique) ---");
        System.out.println("Composition: " + trainFormation);
        System.out.println("Total Bogies: " + trainFormation.size());
    }
}