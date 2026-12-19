package BasicMaths;

import java.util.Scanner;

public class Reverse_a_number {
    public  static int reverseNumber(int n) {
        int rev = 0;
        int copy = n;
        while(copy>0){
            int digit = copy % 10;
            rev = rev * 10 + digit;
            copy /= 10;
        }
        return rev;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = reverseNumber(n);
        System.out.println("The Reverse number of [" + n + "] = " + ans );
        sc.close();
    }
}
