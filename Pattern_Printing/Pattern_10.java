package Pattern_Printing;

import java.util.Scanner;

public class Pattern_10 {
    private static  void sol(int n){
        for(int i = 1;i<=2*n-1;i++){
            int num = i;
            if(i>n){
                num = 2*n - i ;
            }
            for(int j = 1;j<=num;j++){
                System.out.print("*");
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
