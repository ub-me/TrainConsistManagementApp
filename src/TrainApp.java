import java.util.*;
import java.util.stream.Collectors;

public class TrainApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // =========================
        // UC9: Group Bogies by Type
        // =========================

        List<Bogie> bogies = new ArrayList<>();

        // Add bogies
        bogies.add(new Bogie("Sleeper", 72, "Passenger"));
        bogies.add(new Bogie("AC Chair", 60, "Passenger"));
        bogies.add(new Bogie("First Class", 24, "Passenger"));
        bogies.add(new Bogie("Cargo Rectangular", 100, "Goods"));
        bogies.add(new Bogie("Cargo Cylindrical", 120, "Goods"));

        // Display all bogies
        System.out.println("\nAll Bogies:");
        System.out.println(bogies);

        // Group by type
        Map<String, List<Bogie>> grouped = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        // Display grouped result
        System.out.println("\nGrouped Bogies:");

        grouped.forEach((key, value) -> {
            System.out.println(key + " → " + value);
        });// =========================
// UC10: Total Seat Calculation (reduce)
// =========================

// Calculate total capacity
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)          // extract capacity
                .reduce(0, Integer::sum);      // sum all values

        System.out.println("\nTotal Seating Capacity: " + totalSeats);
    }
}
