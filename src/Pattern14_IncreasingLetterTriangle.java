import java.util.*;

public class Pattern14_IncreasingLetterTriangle {
    public void Pattern14(int n) {
        for(int i=0; i<n; i++) {
            for(char ch = 'A'; ch <= 'A'+i; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Pattern14_IncreasingLetterTriangle s = new Pattern14_IncreasingLetterTriangle();
        s.Pattern14(n);
    }
}