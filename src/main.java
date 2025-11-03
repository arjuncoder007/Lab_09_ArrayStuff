import java.util.Random;
import java.util.Scanner;

public class main {

    // Placeholder for Scanner object used by SafeInput
    private static final Scanner PIPE = new Scanner(System.in);

    // PLACEHOLDER for SafeInput.getRangedInt() - REPLACE with your actual method
    private static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        System.out.print(prompt);
        // Returns a fixed value for demonstration
        return 50;
    }

    public static void main(String[] args) {

        Random rnd = new Random();

        System.out.println("--- Starting Lab 09: Array Stuff ---");

        // --- Task 1: Declare array dataPoints (length 100) ---
        System.out.println("\n--- Task 1: Array Declaration ---");
        int[] dataPoints = new int[100];
        System.out.println("dataPoints array of size 100 declared.");

        // --- Task 2: Initialize array elements with random values (1 to 100) ---
        System.out.println("\n--- Task 2: Array Initialization ---");

        for (int i = 0; i < dataPoints.length; i++) {
            // rnd.nextInt(100) gives 0-99. Adding 1 shifts the range to 1-100 [cite: 17, 18]
            dataPoints[i] = rnd.nextInt(100) + 1;
        }
        System.out.println("Array initialized with random values (1-100).");

        // --- Task 3: Display Array Values ---
        System.out.println("\n--- Task 3: Display Array Values ---");

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            // Print the separator " | " for all elements except the last one
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println(); // Newline after array display

// --- Task 4: Calculate and Display Sum and Average ---
        System.out.println("\n--- Task 4: Calculate Sum and Average ---");

        int sum = 0;
        for (int dataPoint : dataPoints) {
            sum += dataPoint;
        }

        // Cast sum to double for accurate division
        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the values in the dataPoints array is: **" + sum + "**.");
        System.out.println("The average of the random array dataPoints is: **" + average + "**.");

// --- Task 5: Get user input (1 to 100) ---
        // NOTE: Task 5 requires SafeInput.getRangedInt(). The placeholder is used here.
        int userValue = getRangedInt(PIPE, "Enter an integer value (1-100) to search for: ", 1, 100);

        // --- Task 6: Count occurrences of the user's value ---
        System.out.println("\n--- Task 6: Count Occurrences ---");

        int count = 0;
        for (int dataPoint : dataPoints) {
            if (dataPoint == userValue) {
                count++;
            }
        }

        System.out.println("The value **" + userValue + "** was found **" + count + "** times in the array.");

// --- Task 7: Find First Occurrence (Short Circuit) ---
        System.out.println("\n--- Task 7: First Occurrence Search ---");

        // Prompt the user again for a value (Task 7 requirement)
        int firstSearchValue = getRangedInt(PIPE, "Enter an integer value (1-100) to search for the first occurrence: ", 1, 100);

        int firstPosition = -1; // -1 indicates "not found"

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == firstSearchValue) {
                firstPosition = i;
                break; // Short circuit the loop!
            }
        }

        // Display the result
        if (firstPosition != -1) {
            System.out.println("The value **" + firstSearchValue + "** was found at array index **" + firstPosition + "**.");
        } else {
            System.out.println("The value **" + firstSearchValue + "** was not found in the array.");
        }

// --- Task 8: Find Min and Max Values ---
        System.out.println("\n--- Task 8: Find Min and Max ---");

        // Assume the first element is initially the min and max [cite: 65]
        int min = dataPoints[0];
        int max = dataPoints[0];

        // Loop through the array to find the true min and max
        for (int dataPoint : dataPoints) {
            if (dataPoint < min) {
                min = dataPoint;
            }
            if (dataPoint > max) {
                max = dataPoint;
            }
        }

        System.out.println("The minimum value found in the dataPoints array is: **" + min + "**.");
        System.out.println("The maximum value found in the dataPoints array is: **" + max + "**.");


// --- Task 9: Call the getAverage static method ---
        System.out.println("\n--- Task 9: Call Static Method ---");

        System.out.println("Average of dataPoints is: **" + getAverage(dataPoints) + "**.");

    } // End of main method

    // --- Task 9: Static Method Definition ---
    /**
     * Calculates the average of an array of integers.
     * @param values The array of int values.
     * @return The average as a double.
     */
    public static double getAverage(int values[]) {
        // Calculate the sum
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        // Return the average, ensuring double division
        return (double) sum / values.length;
    }

}