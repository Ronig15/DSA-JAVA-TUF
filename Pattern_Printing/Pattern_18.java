package Pattern_Printing;

import java.util.Scanner;

public class Pattern_18 {
    private static  void sol(int n){
        for(int i = 1;i<=n;i++){
            char ch =(char)('A'+n-i);
            for(int j = 1;j<=i;j++){
                System.out.print(ch+" ");
                ch++;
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
