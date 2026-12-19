package BasicMaths;

import java.util.Scanner;

public class Count_number_of_odd_digits_in_a_number {
    public static int countOddDigit(int n) {
        if(n == 0) return 0;
        int count = 0;
        while(n > 0){
            int digit = n % 10 ;
            if(digit % 2 !=0){
                count++;
            }
            n/=10;
        }
        return count;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = countOddDigit(n);
        System.out.println("The number of Odd Digits in [" + n + "] = " + ans );
        sc.close();
    }
}
