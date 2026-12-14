package Pattern_Printing;

import java.util.Scanner;

public class Pattern_08 {
    private static  void sol(int n){
        for (int i = 0;i<n;i++){
            for(int j = 0;j<i;j++){
                System.out.print("  ");
            }
            for(int k = 2*(n-i)-1;k>0;k--){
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
