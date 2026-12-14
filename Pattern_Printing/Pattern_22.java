package Pattern_Printing;

import java.util.Scanner;

public class Pattern_22 {
    private static void sol(int n){
        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {
                int top = i;
                int left = j;
                int right = (2 * n - 2) - j;
                int bottom = (2 * n - 2) - i;
                int value = n - Math.min(Math.min(top, bottom), Math.min(left, right));
                System.out.print(value);
                if (j < 2 * n) System.out.print(" ");
            }
            System.out.println();
        }
    }
    static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sol(n);
    }
}
