package Pattern_Printing;

import java.util.Scanner;

public class Pattern_13 {
    private static  void sol(int n){
        int count = 1;
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(count+" ");
                count++;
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
