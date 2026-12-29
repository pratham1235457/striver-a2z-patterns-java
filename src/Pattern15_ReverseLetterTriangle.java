import java.util.*;

public class Pattern15_ReverseLetterTriangle {
    public void Pattern16(int n) {
        for(int i=n; i>=1; i--) {
            for(char ch = 'A'; ch<'A'+i; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Pattern15_ReverseLetterTriangle s = new Pattern15_ReverseLetterTriangle();
        s.Pattern16(n);
    }
}