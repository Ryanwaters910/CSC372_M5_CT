import java.util.Scanner;

public class RecursiveSum {

    // Recursively sum the first n elements of arr (0..n-1)
    private static double sum(double[] arr, int n) {
        if (n == 0) return 0.0;               // base case
        return sum(arr, n - 1) + arr[n - 1];  // recursive case
    }

    // Read exactly count numbers from stdin with validation
    private static double[] readNumbers(Scanner sc, int count) {
        double[] values = new double[count];
        for (int i = 0; i < count; i++) {
            while (true) {
                System.out.print("Enter number " + (i + 1) + " of " + count + ": ");
                if (sc.hasNextDouble()) {
                    values[i] = sc.nextDouble();
                    break;
                } else {
                    String bad = sc.next();
                    System.out.println("'" + bad + "' isn't a valid number. Try again.");
                }
            }
        }
        return values;
    }

    public static void main(String[] args) {
        final int COUNT = 5;
        System.out.println("=== Module 5: Recursive Sum of " + COUNT + " Numbers ===");

        try (Scanner sc = new Scanner(System.in)) {
            double[] values = readNumbers(sc, COUNT);

            double total = sum(values, values.length);

            System.out.print("You entered: ");
            for (int i = 0; i < values.length; i++) {
                System.out.print(values[i]);
                if (i < values.length - 1) System.out.print(", ");
            }
            System.out.println();

            System.out.printf("Recursive Sum = %.6f%n", total);
        }
    }
}