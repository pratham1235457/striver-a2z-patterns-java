import java.util.*;

public class Pattern22_TheNumberPattern {
    public void Pattern22(int n) {
        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {
                int top = i;
                int left = j;
                int right = (2 * n - 2) - j;
                int down = (2 * n - 2) - i;
                int layer = Math.min(Math.min(top, down), Math.min(left, right));
                System.out.print((n - layer) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Pattern22_TheNumberPattern sol = new Pattern22_TheNumberPattern();
        sol.Pattern22(n);
    }
}