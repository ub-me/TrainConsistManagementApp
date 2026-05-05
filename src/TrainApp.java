import java.util.*;

public class TrainApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // UC1: Initialize
        List<String> trainConsist = new ArrayList<>();
        System.out.println("Initial bogie count: " + trainConsist.size());

        // =========================
        // UC2: Passenger Bogies
        // =========================
        List<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("\nPassenger bogies:");
        System.out.println(passengerBogies);

        passengerBogies.remove("AC Chair");

        System.out.println("\nAfter removal:");
        System.out.println(passengerBogies);

        System.out.println("\nSleeper exists? " + passengerBogies.contains("Sleeper"));

        // =========================
        // UC3: Unique Bogie IDs
        // =========================
        Set<String> bogieIds = new HashSet<>();

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        System.out.println("\nUnique Bogie IDs:");
        System.out.println(bogieIds);

        System.out.println("\nProgram continues...");
        // =========================
// UC4: Ordered Train Consist
// =========================

        LinkedList<String> train = new LinkedList<>();

// Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        System.out.println("\nInitial Train Consist:");
        System.out.println(train);

// Insert Pantry Car at position 2
        train.add(2, "Pantry");

        System.out.println("\nAfter adding Pantry at position 2:");
        System.out.println(train);

// Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        System.out.println("\nAfter removing first and last bogie:");
        System.out.println(train);
        // =========================
// UC5: LinkedHashSet (Ordered + Unique)
// =========================

        LinkedHashSet<String> trainFormation = new LinkedHashSet<>();

// Add bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

// Add duplicate intentionally
        trainFormation.add("Sleeper"); // duplicate (ignored)

// Display formation
        System.out.println("\nTrain Formation (Ordered & Unique):");
        System.out.println(trainFormation);
        // =========================
// UC6: Bogie Capacity Mapping (HashMap)
// =========================

        HashMap<String, Integer> bogieCapacity = new HashMap<>();

// Add bogie-capacity pairs
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 60);
        bogieCapacity.put("First Class", 24);

// Display capacities
        System.out.println("\nBogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
        // =========================
// UC7: Sort Bogies by Capacity
// =========================

        List<Bogie> bogies = new ArrayList<>();

// Add bogie objects
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("\nBefore Sorting:");
        System.out.println(bogies);

// Sort using Comparator (by capacity)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\nAfter Sorting (Ascending by Capacity):");
        System.out.println(bogies);
        // =========================
// UC8: Filter Bogies using Stream
// =========================

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury AC", 80));

        System.out.println("\nAll Bogies:");
        System.out.println(bogies);

// Filter: capacity > 60
        List<Bogie> filtered = bogies.stream()
                .filter(b -> b.capacity > 60)
                .toList();

        System.out.println("\nFiltered Bogies (Capacity > 60):");
        System.out.println(filtered);
    }
}