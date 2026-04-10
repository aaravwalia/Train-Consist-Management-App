import java.util.LinkedList;

/**
 * UC4: Maintain Ordered Bogie IDs (LinkedList)
 * Models the physical chaining of bogies where sequence matters.
 */
public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC4) ===");

        // 1. Initialize the LinkedList
        // Unlike ArrayList, LinkedList is better for frequent insertions at the ends.
        LinkedList<String> trainConsist = new LinkedList<>();

        // 2. Add Bogies to the train (Order Preservation)
        System.out.println("Status: Building the train sequence...");
        trainConsist.add("Engine");   // Position 0
        trainConsist.add("Sleeper");  // Position 1
        trainConsist.add("AC");       // Position 2
        trainConsist.add("Cargo");    // Position 3
        trainConsist.add("Guard");    // Position 4

        System.out.println("Initial Sequence: " + trainConsist);

        // 3. Insert a Pantry Car at position 2 (Middle Insertion)
        // LinkedList handles this by changing references of adjacent nodes.
        System.out.println("\nStatus: Inserting [Pantry Car] for long-distance service...");
        trainConsist.add(2, "Pantry Car");
        System.out.println("After Insertion: " + trainConsist);

        // 4. Detach Bogies (Head and Tail operations)
        // removeFirst() and removeLast() are unique to LinkedList/Deque.
        System.out.println("\nStatus: Detaching Engine and Guard Coach for maintenance...");
        trainConsist.removeFirst();
        trainConsist.removeLast();

        // 5. Display the final ordered train consist
        System.out.println("\n--- Final Ordered Train Consist ---");
        System.out.println("Current Bogies: " + trainConsist);
        System.out.println("Total Count: " + trainConsist.size());
    }
}