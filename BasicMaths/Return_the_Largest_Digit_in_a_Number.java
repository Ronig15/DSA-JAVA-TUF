package BasicMaths;

import java.util.Scanner;

public class Return_the_Largest_Digit_in_a_Number {
    public static int largestDigit(int n) {
        int largest = 0;
        while(n>0){
            int digit = n % 10;
            largest = Math.max(largest, digit);
            n /= 10;
        }
        return largest;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = largestDigit(n);
        System.out.println("The Largest Digit of [" +n+"] = " + ans );
        sc.close();
    }
}
