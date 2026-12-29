import java.util.*;

class Pattern20_SymmetricButterflyPattern {
    public void Pattern20(int n) {
       for(int i=0; i<n; i++) {
           for(int j=0; j<=i; j++) {
               System.out.print("*");
           }

           for(int j=0; j<2*n-2*i-2; j++) {
               System.out.print(" ");
           }

           for(int j=0; j<=i; j++) {
               System.out.print("*");
           }
           System.out.println();
       }

        for(int i=n-1; i>=1; i--) {
           for(int j=0; j<i; j++) {
               System.out.print("*");
           }

           for(int j=0; j<2*(n-i); j++) {
               System.out.print(" ");
           }

           for(int j=0; j<i; j++) {
               System.out.print("*");
           }
           System.out.println();
       }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Pattern20_SymmetricButterflyPattern sol = new Pattern20_SymmetricButterflyPattern();
        sol.Pattern20(n);
    }
}