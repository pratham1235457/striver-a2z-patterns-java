import java.util.Scanner;

public class Pattern09_DiamondStarPattern {
    public static void Pattern09(int n)
    {
        // Print the upper half of the diamond.
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= i; j++)
                System.out.print("* ");

            System.out.println();
        }

        // Print the lower half of the diamond.
        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= i; j++)
                System.out.print("* ");

            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int n = 5;

        Pattern09(n);
    }
}
