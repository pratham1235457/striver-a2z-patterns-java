import java.util.*;

public class Pattern02_RightAngledTriangle {
    // Pattern 02: Right-Angled Triangle Star Pattern
    public void Pattern02(int n) {
        // Outer loop: rows ke liye (0 se n-1 tak)
        for (int i = 0; i < n; i++) {
            // Inner loop: columns (stars) ke liye
            // Har row mein (i + 1) stars print honge
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            // Ek row complete hone ke baad next line mein jaane ke liye
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // User se input lena (kitni rows chahiye)
        int n = sc.nextInt();

        // Pattern02 class ka object banakar function call karna
        Pattern02_RightAngledTriangle sol = new Pattern02_RightAngledTriangle();
        sol.Pattern02(n);

        // Scanner close karna
        sc.close();
    }
}