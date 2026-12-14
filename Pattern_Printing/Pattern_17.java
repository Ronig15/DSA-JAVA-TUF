package Pattern_Printing;

import java.util.Scanner;

public class Pattern_17 {
    private static  void sol(int n){
        for(int i = 1;i<=n;i++){
            char ch ='A';
            for(int j = n-1;j>=i;j--){
                System.out.print(" ");
            }
            for(int j = 1;j<=2*i-1;j++){
                System.out.print(ch);
                if(j>=i){
                    ch--;
                }else{
                    ch++;
                }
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
