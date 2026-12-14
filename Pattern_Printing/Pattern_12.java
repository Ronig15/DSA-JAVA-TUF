package Pattern_Printing;

import java.util.Scanner;

public class Pattern_12 {
    private static  void sol(int n){
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(j);
            }
            for(int k = 0;k<2*(n-i);k++){
                System.out.print(" ");
            }
            for(int j = i;j>0;j--){
                System.out.print(j);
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
