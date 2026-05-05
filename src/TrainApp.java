public class TrainApp {

    // Search operation with validation
    public static boolean searchBogie(String[] bogies, String key) {

        // ✅ Fail-fast validation
        if (bogies == null || bogies.length == 0) {
            throw new IllegalStateException("No bogies available. Cannot perform search operation.");
        }

        // 🔍 Linear search
        for (String bogie : bogies) {
            if (bogie.equals(key)) {
                return true;
            }
        }

        return false;
    }

    // Main method for testing UC20
    public static void main(String[] args) {

        // Test Case 1: Empty array → Exception
        try {
            String[] bogies1 = {};
            System.out.println(searchBogie(bogies1, "BG101"));
        } catch (IllegalStateException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // Test Case 2: Bogie found
        String[] bogies2 = {"BG101", "BG205", "BG309"};
        System.out.println("Found BG205: " + searchBogie(bogies2, "BG205"));

        // Test Case 3: Bogie not found
        System.out.println("Found BG999: " + searchBogie(bogies2, "BG999"));

        // Test Case 4: Single element case
        String[] bogies3 = {"BG101"};
        System.out.println("Found BG101: " + searchBogie(bogies3, "BG101"));
    }
}