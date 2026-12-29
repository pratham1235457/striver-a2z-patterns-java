import java.util.*;

class Pattern16_AlphaRampPattern {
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

        Pattern16_AlphaRampPattern s = new Pattern16_AlphaRampPattern();
        s.Pattern16(n);
    }
}