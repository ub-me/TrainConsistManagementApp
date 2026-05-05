import java.util.Arrays;

public class TrainApp {

    // Binary Search Method
    public static boolean binarySearch(String[] bogieIds, String key) {
        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            int cmp = bogieIds[mid].compareTo(key);

            if (cmp == 0)
                return true;
            else if (cmp < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {

        // UC19: Binary Search

        String[] bogieIds = {"BG309", "BG101", "BG550", "BG205", "BG412"};

        // Step 1: Sort (MANDATORY)
        Arrays.sort(bogieIds);

        System.out.println("Sorted Bogie IDs: " + Arrays.toString(bogieIds));

        // Step 2: Search
        String searchKey = "BG205";

        boolean found = binarySearch(bogieIds, searchKey);

        // Step 3: Output
        if (found)
            System.out.println("Bogie " + searchKey + " FOUND");
        else
            System.out.println("Bogie " + searchKey + " NOT FOUND");
    }
}