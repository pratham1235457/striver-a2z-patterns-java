import java.util.*;

public class Pattern03_RightAngledNumberTriangle {
    // Pattern 03: Right-Angled Number Triangle
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User se input lena (kitni rows chahiye)
        int n = sc.nextInt();

        // Outer loop: rows ke liye (1 se n tak)
        for (int i = 1; i <= n; i++) {
            // Inner loop: har row mein 1 se i tak numbers print karne ke liye
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            // Ek row complete hone ke baad next line mein jaane ke liye
            System.out.println();
        }

        // Scanner close karna
        sc.close();
    }
}