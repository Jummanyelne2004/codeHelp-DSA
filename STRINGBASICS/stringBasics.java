package STRINGBASICS;

public class stringBasics {

    // public static void countConsonants (String str) {
    //     int count = 0;
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
    //             if((ch != 'a' && ch !='e' && ch != 'i' && ch !='o' && ch != 'u') && (ch !='A' && ch != 'E' && ch !='I' && ch != 'O' && ch !='U')){
    //                 count++;
    //             }
    //         }
    //     }
    //     System.out.println(count);
    // }

    // public static void charFrequency (String str, char target) {
    //     int count = 0;
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         if(ch == target) {
    //             count++;
    //         }   
    //     }
    //     System.out.println(count);
    // }

    // public static void removeAllSpace (String str) {
    //     for(int i=0; i<str.length(); i++){
    //         // char ch = str.charAt(i);
    //         if(str.charAt(i) != ' ') {
    //             System.out.print(str.charAt(i));
    //         }
    //     }
    // }

    // public static void stringToUppercase (String str) {
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         if(ch >= 'a' && ch <= 'z'){
    //             ch = (char) (ch-32);
    //             System.out.print(ch);
    //         }
    //     }
    // }

    // public static void countWord (String str) {
    //     int count = 1;
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         if(ch == ' '){
    //             count++;
    //         }
    //     }
    //     System.out.println("words in a sentence : " + count);
    // }

    public static void checkDigitInString (String str) {
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            System.out.println(ch);
            System.out.println((int)ch);
            if(ch == (int)ch){
                System.out.println("Digit");
            }
        }
    }

    public static void main(String[] args) {

        String str = "1wert34";
        char ch = '1';
        int c  = 1;
        System.out.println(ch == c);

        checkDigitInString(str);

    }
    
}
