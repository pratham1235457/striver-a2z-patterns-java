import java.util.*;

public class Pattern18_AlphaTrianglePattern {
    public void Pattern18(int n) {
        char lastChar = (char)('A' + n - 1);
        for(int i=0; i<n; i++) {
            for(char ch=(char)(lastChar-i); ch<=lastChar; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Pattern18_AlphaTrianglePattern sol = new Pattern18_AlphaTrianglePattern();
        sol.Pattern18(n);
    }
}