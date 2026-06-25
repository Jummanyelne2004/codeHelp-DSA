package BASICS;
import java.util.Scanner;


public class javaBasics{

    static int number = 10;
    
    // public static void print10KaTable(){
    //     for(int i=1; i<=10; i++){
    //         System.out.println("10 X " + i + " = " + (10*i));
    //     }
    // }

    // public static void printSum(int a, int b){
    //     int sum = a + b;
    //     System.out.println("Sum: " + sum);
    // }

    // public static int printSumWithOUtPramas(){
    //     int a = 1322313;
    //     int b = 1233223;
    //     int sum = a + b;
    //     return sum;
    // }

    // public static int calculatePercentage(int obtainedMarks, int totalMarks){
    //     int percentage = (obtainedMarks * 100) / totalMarks;
    //     return percentage;
    // }

    
    // String

    // public static void printCharacters(String str){
    //     for(int i=0; i<str.length(); i++){
    //         System.out.println(str.charAt(i));
    //     }
    //     char [] charArray = str.toCharArray();
    //     for(char c : charArray){
    //         System.out.println(c);
    //     }
    // }

    // public static void countLength(String str){
    //     int count = 0;
    //     for(int i=0; i<str.length(); i++){
    //         count++;
    //     }
    //     System.out.println("Length of the string is: " + count);
    // }
    
    // public static void countLength(String str){
    //     int count = 0;
    //     for(int i=0; i<str.length(); i++){
    //         count++;
    //     }
    //     System.out.println("Length of the string is: " + count);
    // }

    // public static void countVowels(String str){
    //     int count = 0;
    //     for(int i=0; i<str.length(); i++){
    //         char c = str.charAt(i);
    //         if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
    //             count++;
    //         }
    //     }
    //     System.out.println("Length of the string is: " + count);
    // }

    // public static void reverseStr(String str){
        // int start = 0;
        // int end = str.length();
        // char [] ch = str.toCharArray();
        // while(start <= end){
        //     char temp = ch[start];
        //     ch[start] = ch[end-1];
        //     ch[end-1] = temp;
        //     start++;
        //     end--;
        // }
        // System.out.println(new String(ch)); 
    // }

    public static void palindromeStr(String str) {
        String reverseStr = "";
        for(int i=str.length()-1; i>=0; i--){
            reverseStr += str.charAt(i);
        }
        if(str.equalsIgnoreCase(reverseStr)){
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }

    public static void main(String[] args) {

        // STRINGS

        Scanner sc = new Scanner(System.in);
        String str = "Racecar";
        palindromeStr(str);
        
       

        sc.close();

        // // METHODS
        // Scanner sc = new Scanner(System.in);
        // int math = 79;
        // int physics = 56;
        // int chemistry = 78;
        // int biology = 89;
        // int computer = 92;
        // int obtainedMarks = math + physics + chemistry + biology + computer;
        // int totalMarks = 500;
        // int percentage = calculatePercentage(obtainedMarks, totalMarks);
        // System.out.println("Percentage: " + percentage + "%");
    
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a marks of 5 Subjects: ");
        // int math = sc.nextInt();
        // int physics = sc.nextInt();
        // int chemistry = sc.nextInt();
        // int biology = sc.nextInt();
        // int computer = sc.nextInt();
        // int minMarks = Math.min
        //     (Math.min
        //     (Math.min
        //     (Math.min(math, physics), chemistry), biology),
        //     computer);
        // int totalMarks = math + physics + chemistry + biology + computer - minMarks;
        // double percentage = (totalMarks / 400.0) * 100;
        // System.out.println("Total Marks (excluding lowest): " + totalMarks);
        // System.out.println("Percentage: " + percentage + "%");
    
        // LOOPS
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int n = sc.nextInt(); 
        // int i=0;
        // do{
        //     System.out.println(i);
        //     ++i;
        //     System.out.println("preincrement" + i);
        // }while(i<12);




    }   

}