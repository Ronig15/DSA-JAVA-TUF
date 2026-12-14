package Pattern_Printing;

import java.util.Scanner;

public class Pattern_15 {
    private static  void sol(int n){
        for(int i = 0;i<n;i++){
            for(char ch = 'A'; ch<'A'+n-i;ch++){
                System.out.print(ch);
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
