import java.util.HashMap;
import java.util.Map;

/**
 * UC6: Map Bogie to Capacity (HashMap)
 * Demonstrates associating data (Value) with a specific identifier (Key).
 */
public class TrainApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC6) ===");

        /* * 1. Initialize HashMap
         * Key: String (Bogie Type)
         * Value: Integer (Seating/Load Capacity)
         */
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // 2. Map Bogies to their respective capacities using put()
        System.out.println("Status: Mapping bogies to operational capacities...");
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 56);
        bogieCapacityMap.put("First Class", 24);
        bogieCapacityMap.put("General", 90);

        // 3. Fast Lookup Example
        // HashMap allows us to find capacity instantly without searching a list.
        String query = "AC Chair";
        System.out.println("Quick Lookup -> Capacity of [" + query + "]: " + bogieCapacityMap.get(query));

        // 4. Iterate through the map using entrySet()
        // This allows us to access both the Key and the Value simultaneously.
        System.out.println("\n--- Train Capacity Summary ---");
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println("Bogie Type: " + entry.getKey() + " | Capacity: " + entry.getValue() + " seats");
        }

        // 5. Total Capacity Calculation (Analytics)
        int totalCapacity = 0;
        for (int capacity : bogieCapacityMap.values()) {
            totalCapacity += capacity;
        }
        System.out.println("\nTotal Passenger Capacity for the Train: " + totalCapacity);
    }
}