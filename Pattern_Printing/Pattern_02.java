package Pattern_Printing;

import java.util.Scanner;

public class Pattern_02 {
    private static  void sol(int n){
        for (int i = 0;i<n;i++){
            for(int j = 0;j<=i;j++){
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
