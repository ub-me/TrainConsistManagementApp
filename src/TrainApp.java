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
    }
}
