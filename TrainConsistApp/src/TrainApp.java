import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * UC7: Sort Bogies by Capacity (Comparator)
 * Demonstrates custom sorting of objects based on specific attributes.
 */

// 1. Create a Bogie class with fields for name and capacity
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // Overriding toString to display bogie details clearly
    @Override
    public String toString() {
        return String.format("%-12s | Capacity: %d seats", name, capacity);
    }
}

public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC7) ===");

        // 2. Create a List<Bogie> to store passenger bogie objects
        List<Bogie> bogies = new ArrayList<>();

        // 3. Add bogies with their respective capacities
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("General", 90));

        System.out.println("Status: Bogie data loaded. Preparing for capacity sorting...");

        // 4. Sort the list using a Comparator (Ascending Order)
        // Comparator.comparingInt() creates a logic to compare bogie capacities
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\n--- Bogies Sorted by Capacity (Low to High) ---");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // 5. Optional: Sort in Descending Order for high-priority planning
        System.out.println("\n--- Bogies Sorted by Capacity (High to Low) ---");
        bogies.sort((b1, b2) -> b2.capacity - b1.capacity);
        bogies.forEach(System.out::println);
    }
}