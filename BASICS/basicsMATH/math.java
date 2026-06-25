package BASICS.basicsMATH;

// import BITMANIPULATION.bit;

public class math {

    // public static void countDigits (int n) {
    //     int count = 0;
    //     while (n>0) {
    //         n = n / 10;
    //         count++;
    //     }
    //     System.out.println("Count Digits in a Number : " + count);
    // }

    // public static void sumOfDigits (int n) {
    //     int sum = 0;
    //     while (n>0) {
    //         int LD = n % 10;
    //         sum += LD;
    //         n /= 10;
    //     }
    //     System.out.println("Sum of digits : " + sum);
    // }

    // public static void reverseNumber (int n) {
    //     int rev = 0;
    //     while(n>0){
    //         int LD = n%10;
    //         rev = rev * 10 + LD;
    //         n /= 10;
    //     }
    //     System.out.println("Reverse a Number : " + rev);
    // }

    // public static void evenOddNumber (int n) {
    //    if(n%2 == 0){
    //     System.out.println("Even");
    //    }else{
    //     System.out.println("Odd");
    //    }
    // }

    // public static boolean isPalindrome (int n) {
    //     int num = n;
    //     int rev = 0;
    //     while(n>0){
    //         int LD = n%10;
    //         rev = rev*10 + LD;
    //         n /= 10;
    //     }
    //     if(num == rev){
    //         return true;
    //     }
    //     return false;
    // }

    public static void primeNumber (int n) {
        for(int i=2; i<=n; i++){
            boolean isPrime = true;
            for(int j=2; j<=Math.sqrt(n); j++){
                if((n%i) == 0){
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(i + " ");
            }
        }
    }

    // public static int factorail (int n) {
    //     int fact = 1;
    //     for(int i=1; i<=n; i++){
    //         fact *= i;
    //     }
    //     return fact;
    // }

    // public static void GCD (int a, int b) {
    //     while(b != 0){
    //         int temp = b;
    //         b = a%b;
    //         a = temp;
    //     }
    //     System.out.println("GCD = " + a);
    // }

    // public static void LCM (int a, int b) {
    //     int x = a;
    //     int y = b;
    //     while(y != 0){
    //         int temp = y;
    //         y = x%y;
    //         x = temp;
    //     }
    //     System.out.println("GCD = " + x);
    //     int gcd = x;
    //     System.out.println("LCM : " + (a*b)/gcd);
    // }

    // public static int countDigit (int n) {
    //     int count = 0;
    //     while(n>0){
    //         int LD = n%10;
    //         count++;
    //         n /= 10;
    //    }
    //    return count;
    // }

    // public static boolean armstrongNumber (int n) {
    //     int num = n;
    //     int sum = 0;
    //     int a = countDigit(num);
    //     System.out.println(a);
    //     while(n>0){
    //         int LD = n%10;
    //         sum += (int)Math.pow(LD, a);
    //         n /= 10;
    //     }
    //     if(num == sum){
    //         return true;
    //     }
    //     return false;
    // }

    // public static void powerOfNum (int a, int n) {
    //     int ans = (int) Math.pow(a, n);
    //     System.out.println(ans);
    // }

    // public static void perfectNumber (int n) {
    //     int num = n;
    //     int sum = 0;
    //     for(int i=1; i<n; i++){
    //         if((n%i) == 0){
    //             sum += i;
    //             System.out.println("Proper divisors are :" + i);
    //         }
    //     }
    //     if(num == sum){
    //         System.out.println("Perfect Number " + sum);
    //     } else {
    //         System.out.println("Not Perfect Number");
    //     }
    // }

    public static void main(String[] args) {
        
        int n = 32;
        primeNumber(n);
        
    }
    
}
