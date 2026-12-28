import java.util.*;

/**
 * Prints a solid n x n rectangular (square) star pattern.
 *
 * Example (n = 4):
 * ****
 * ****
 * ****
 * ****
 */
public class Pattern01_RectangularStar {

    /**
     * Renders a solid square made of '*' characters.
     *
     * @param n number of rows and columns (expected to be non-negative)
     */
    public static void solidRectangle(int n) {
        // Outer loop controls the number of rows
        for (int i = 0; i < n; i++) {
            // Inner loop prints 'n' stars on the current row
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            // Move to the next line after finishing a row
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read grid dimension from standard input
        int n = sc.nextInt();

        // Static methods can be called directly, though instance syntax also works
        Pattern01_RectangularStar sol = new Pattern01_RectangularStar();
        sol.solidRectangle(n);

        // Close the scanner to avoid resource leaks in standalone runs
        sc.close();
    }
}