package lab7;

import java.util.Arrays;

/**
 * Driver class to test {@link NumberSorter} in ascending and descending modes.
 */
public class NumberSorterDriver {

    /**
     * Runs test arrays through {@link NumberSorter}.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        NumberSorter sorter = new NumberSorter();

        int[] sample1 = {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0};
        int[] sample2 = {1, 2, 3, 4};
        int[] sample3 = {4, 3, 2, 1};

        System.out.println("--- Default (Ascending) Sort ---");
        sorter.sort(sample1);
        System.out.println("sample1: " + Arrays.toString(sample1));

        sorter.sort(sample2);
        System.out.println("sample2: " + Arrays.toString(sample2));

        sorter.sort(sample3);
        System.out.println("sample3: " + Arrays.toString(sample3));

        int[] desc1 = {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0};
        int[] desc2 = {1, 2, 3, 4};
        int[] desc3 = {4, 3, 2, 1};

        System.out.println("\n--- Explicit Ascending Sort (ascending = true) ---");
        sorter.sort(desc2, true);
        System.out.println("desc2: " + Arrays.toString(desc2));

        System.out.println("\n--- Descending Sort (ascending = false) ---");
        sorter.sort(desc1, false);
        System.out.println("desc1: " + Arrays.toString(desc1));

        sorter.sort(desc3, false);
        System.out.println("desc3: " + Arrays.toString(desc3));
    }
}