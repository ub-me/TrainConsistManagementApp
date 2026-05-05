import java.util.*;
import java.util.stream.Collectors;
import java.util.regex.*;

public class TrainApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // UC1–UC10 code here...

        // =========================
        // UC11: Regex Validation
        // =========================

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter Train ID: ");
        String trainId = sc.nextLine();

        System.out.print("Enter Cargo Code: ");
        String cargoCode = sc.nextLine();

        String trainRegex = "TRN-\\d{4}";
        String cargoRegex = "PET-[A-Z]{2}";

        Pattern trainPattern = Pattern.compile(trainRegex);
        Pattern cargoPattern = Pattern.compile(cargoRegex);

        Matcher trainMatcher = trainPattern.matcher(trainId);
        Matcher cargoMatcher = cargoPattern.matcher(cargoCode);

        if (trainMatcher.matches()) {
            System.out.println("Train ID is VALID");
        } else {
            System.out.println("Train ID is INVALID");
        }

        if (cargoMatcher.matches()) {
            System.out.println("Cargo Code is VALID");
        } else {
            System.out.println("Cargo Code is INVALID");
        }
// =========================
// UC12: Safety Compliance Check
// =========================

        List<GoodsBogie> goodsBogies = new ArrayList<>();

// Add goods bogies
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Box", "Grain"));

// Try invalid case (uncomment to test)
// goodsBogies.add(new GoodsBogie("Cylindrical", "Coal"));

        System.out.println("\nGoods Bogies:");
        System.out.println(goodsBogies);

// Safety check using allMatch
        boolean isSafe = goodsBogies.stream()
                .allMatch(b ->
                        !b.type.equals("Cylindrical") ||
                                b.cargo.equals("Petroleum")
                );

        System.out.println("\nSafety Status:");
        if (isSafe) {
            System.out.println("Train is SAFE ✅");
        } else {
            System.out.println("Train is UNSAFE ❌");
        } // =========================
// UC13: Performance Comparison
// =========================

// Create large dataset
        List<Bogie> bigList = new ArrayList<>();

        for (int i = 1; i <= 100000; i++) {
            bigList.add(new Bogie("Bogie" + i, (i % 100) + 20, "Passenger"));
        }

// -------------------------
// Loop-based filtering
// -------------------------
        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bigList) {
            if (b.capacity > 60) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

// -------------------------
// Stream-based filtering
// -------------------------
        long startStream = System.nanoTime();

        List<Bogie> streamResult = bigList.stream()
                .filter(b -> b.capacity > 60)
                .toList();

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

// -------------------------
// Output Results
// -------------------------
        System.out.println("\nLoop Result Size: " + loopResult.size());
        System.out.println("Stream Result Size: " + streamResult.size());

        System.out.println("\nLoop Execution Time: " + loopTime + " ns");
        System.out.println("Stream Execution Time: " + streamTime + " ns");// =========================
// UC14: Custom Exception Handling
// =========================

        try {
            PassengerBogie b1 = new PassengerBogie("Sleeper", 72);
            System.out.println("\nCreated: " + b1);

            // Invalid case
            PassengerBogie b2 = new PassengerBogie("AC Chair", -10);
            System.out.println("Created: " + b2);

        } catch (InvalidCapacityException e) {
            System.out.println("\nError: " + e.getMessage());
        }   }
}
