package ARRAYBASICS.OneDArray;

public class array {

    // public static int sumOfElements (int arr[]) {
    //     int sum = 0;
    //     for(int i=0; i<arr.length; i++){
    //         sum += arr[i];
    //     }
    //     return sum;
    // }

    // public static int maximumElement (int arr[]) {
    //     int MAX = Integer.MIN_VALUE;
    //     for(int i=0; i<arr.length; i++){
    //         if(MAX < arr[i]){
    //             MAX = arr[i];
    //         }
    //     }
    //     return MAX;
    // }

    // public static int minimumElement (int arr[]) {
    //     int MIN = Integer.MAX_VALUE;
    //     for(int i=0; i<arr.length; i++){
    //         if(MIN > arr[i]){
    //             MIN = arr[i];
    //         }
    //     }
    //     return MIN;
    // }

    public static void reverseArray (int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while(start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        for(int i=0; i<arr.length; i++){
           System.out.println(arr[i]);
        } 
    }

    // public static int linearSearch (int arr[], int target) {
    //     for(int i=0; i<arr.length; i++){
    //        if(arr[i] == target){
    //         System.out.println(i);
    //        }
    //     } 
    //     return target;
    // }

    public static void main(String[] args) {
     
        // int arr[] =  {1, 2, 3, 4, 5};
        // int target = 3;
        // System.out.println(linearSearch(arr, target));
        
    }
    
}
