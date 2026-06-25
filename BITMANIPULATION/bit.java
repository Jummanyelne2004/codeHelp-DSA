package BITMANIPULATION;

public class bit {

    // public static void oddOrEven(int n) {
    //     int bitMask = 1;
    //     if((n & bitMask )== 0){
    //         System.out.println("Even");
    //     } else {
    //         System.out.println("Odd");
    //     }
    // }

    // public static int getIthBit(int n,int i) {
    //     int bitMask = 1<<i;
    //     if((n & bitMask )== 0){
    //         return 0;
    //     } else {
    //         return 1;
    //     }
    // }

    // public static int setIthBit(int n, int i) {
    //     int bitMask = 1<<i;
    //     return n | bitMask;
    // }

    // public static int clearIthBit(int n, int i) {
    //     int bitMask = 1<<i;
    //     return n & ~bitMask;
    // }

    // public static int updateIthBit(int n, int i, int newBit) {
    //     // if(newBit == 0){
    //     //     return clearIthBit(n, i);
    //     // } else {
    //     //     return setIthBit(n, i);
    //     // }
    //     n = clearIthBit(n, i);
    //     int bitMask = newBit << i;
    //     return n | bitMask;
    // }

    // public static int clearLastIthBit(int n, int i) {
    //     int bitMask = -1 << i;
    //     return n & bitMask;  
    // }

    // public static long clearRangeOfBit(long n, int i, int j) {
    //     int a = ((~0) << (j+1));
    //     System.out.println(a);
    //     int b = (1<<i) - 1;
    //     System.out.println(b);
    //     int bitMask = a|b;
    //     return n & bitMask;
    // }

    // public static void isPowerOfTwo(int n) {
    //     if((n & (n-1))== 0) {
    //         System.out.println("Number is power of 2");
    //     }else{
    //         System.out.println("Number is not power of 2");
    //     }
    // }

    // public static void countSetBits(int n) {
    //     int count = 0;
    //     while(n > 0){ 
    //         if((n&1) != 0){
    //             count++;
    //         }
    //         n = n>>1;
    //     }
    //     System.out.println("Count  : " + count);
    // }

    // public static int fastExponentiation(int a, int n) {
    //     int ans = 1;
    //     while(n>0){
    //         if((n & 1) != 0){
    //             ans = ans * a;
    //             System.out.println("Answer : " + ans);
    //         }
    //         a = a * a;
    //         System.out.println("a : " + a);
    //         n = n>>1;
    //         System.out.println("n : " + n);
    //     }
    //     return ans;
    // }

    // public static void checkEvenOdd (int n) {
    //     if((n & 1) == 0){
    //         System.out.println("Even");
    //     } else{
    //         System.out.println("Odd");
    //     }
    // }

    // public static void checkPowerOfTwo (int n) {
    //  // By SET BIT
    //     int count = 0;
    //     while (n>0) {
    //         if((n&1) != 0){
    //             count++;
    //         }
    //         n = n>>1;
    //     }
    //     System.out.println(count);
    //     if(count == 1){
    //         System.out.println("power of two");
    //     }else{
    //         System.out.println("not a power of two");
    //     }
    // }

    public static void main(String[] args) {

      
        System.out.println(~10);

        // System.out.println(~4);

        // for(char ch='A'; ch<='Z'; ch++){
        //     System.out.print((char) (ch | ' '));
        // }

        

    }

    
}
