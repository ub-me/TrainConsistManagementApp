public class TrainApp {

    public static void main(String[] args) {

        System.out.println("=== UC15: Safe Cargo Assignment ===");

        // Create bogies
        GoodsBogie g1 = new GoodsBogie("Cylindrical");
        GoodsBogie g2 = new GoodsBogie("Rectangular");

        // -------------------------
        // SAFE ASSIGNMENT
        // -------------------------
        try {
            g1.assignCargo("Petroleum");
            System.out.println("Assigned: " + g1);
        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operation completed for g1");
        }

        // -------------------------
        // UNSAFE ASSIGNMENT
        // -------------------------
        try {
            g2.assignCargo("Petroleum"); // ❌ should fail
            System.out.println("Assigned: " + g2);
        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operation completed for g2");
        }

        System.out.println("\nProgram continues safely...");
// =========================
// UC16: Bubble Sort
// =========================

        int[] capacities = {72, 56, 24, 70, 60};

        System.out.println("Before Sorting:");
        printArray(capacities);

// Bubble Sort
        int n = capacities.length;
        for (int i = 0; i < n - 1; i++) {

            // Optional optimization: track if any swap happened
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (capacities[j] > capacities[j + 1]) {
                    // swap
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;

                    swapped = true;
                }
            }

            // If no swaps in a pass, array is already sorted
            if (!swapped) break;
        }

        System.out.println("\nAfter Sorting:");
        printArray(capacities);    }
    static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }}
