import java.util.*;

public class Pattern06_Inverted_Right_Angled_Triangle {
    public static void Pattern06(int n) {
        for(int i=n; i>=1; i--) {
            for(int j=1; j<=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        Pattern06(n);
        sc.close();
    }
}