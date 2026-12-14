package Pattern_Printing;

import java.util.Scanner;

public class Pattern_07 {
    private static  void sol(int n){
        for (int i = 1;i<=n;i++){
            for(int j = n-i ;j>0;j--){
                System.out.print("  ");
            }
            for(int k = 0;k<2*i-1;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sol(n);
    }
}
