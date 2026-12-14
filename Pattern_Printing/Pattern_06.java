package Pattern_Printing;

import java.util.Scanner;

public class Pattern_06 {
    private static  void sol(int n){
        for (int i = n;i>0;i--){
            for(int j = 1;j<=i;j++){
                System.out.print( j+" ");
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