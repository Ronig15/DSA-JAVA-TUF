package BasicMaths;

import java.util.Scanner;

public class Palindrome_Number {
    public static boolean isPalindrome(int n) {
        int copy = n;
        int rev = 0;
        while(n>0){
            int digit = n%10;
            n/=10;
            rev = rev*10 + digit;
        }
        if(rev == copy)return true;
        return false;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = isPalindrome(n);
        if(ans){
            System.out.println(n + " is a Palindrome Number.");
        }else{
            System.out.println(n + " is not a Palindrome Number.");
        }
        sc.close();
    }
}
