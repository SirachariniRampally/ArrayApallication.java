public class ArrayApplication {

    public static void main(String[] args) {

        // -------------------------------
        // 1. Single-Dimensional Array
        // -------------------------------
        int[] numbers = {45, 12, 89, 33, 67};

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        // Loop to calculate sum, max, and min
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // -------------------------------
        // 2. Manual Sorting (Bubble Sort)
        // -------------------------------
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Swap values
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        // -------------------------------
        // 3. Multi-Dimensional Array
        // -------------------------------
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // -------------------------------
        // 4. Exception Handling
        // -------------------------------
        try {
            // Intentionally accessing invalid index
            System.out.println(numbers[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\n⚠ Error: Array index out of bounds handled safely!");
        }

        // -------------------------------
        // 5. Formatted Output
        // -------------------------------
        System.out.println("\n===== ARRAY OPERATIONS RESULTS =====");
        System.out.printf("Sum      : %d%n", sum);
        System.out.printf("Average  : %.2f%n", average);
        System.out.printf("Maximum  : %d%n", max);
        System.out.printf("Minimum  : %d%n", min);

        System.out.println("\nSorted Array (Ascending Order):");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        // Display 2D Array
        System.out.println("\n\n2D Array (Matrix):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
