package BasicMaths;

import java.util.Scanner;
public class Count_all_Digits_of_a_Number {
    public static int countDigit1(int n) {
        if ( n== 0) return 1;
        int count = 0;
        while(n>0){
            count++;
            n /= 10;
        }
        return count;
    }
    public static int countDigit2(int n) {
        if (n == 0) return 1;
        return (int)(Math.log10(n) + 1);
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans1  = countDigit1(n);
        int ans2  = countDigit2(n);
        System.out.println("The number of Digits in [" + n + "] = " + ans1 +"  Approach 1");
        System.out.println("The number of Digits in [" + n + "] = " + ans2 +"  Approach 2");
        sc.close();
    }
}
