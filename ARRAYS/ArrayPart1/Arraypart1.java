package ARRAYS.ArrayPart1;

import java.util.HashSet;

public class Arraypart1 {

    public static double arrayAvg (int arr[]) {
        int size = arr.length;
        double sum = 0;
        for(int i=0; i<size; i++){
            sum += arr[i];
        }
        double avg = sum/size;
        return avg;
    }

    public static int[] multiplyByTen (int arr[]) {
        int size = arr.length;
        int array [] = new int [size];
        for(int i=0; i<arr.length; i++){
            array[i] = arr[i] * 10;
        }
        return array;
    }

    public static int searchElementInArr (int arr[], int target) {
        for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                return i ;
            }
        }
        return -1;
    }
    
    public static int findMax (int arr[]) {
        int max = 0;
        for(int i=0; i<arr.length; i++){
            // if(max < arr[i]){
                max = Math.max(max, arr[i]);
            // }
        }
        return max;
    }

    public static int[] posNegSum (int arr[]) {
        int posSum = 0;
        int negSum = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > 0){
                posSum += arr[i];
            }else{
                negSum += arr[i];
            }
        }
        int ans[] = {posSum, negSum};
        return ans;
    }

    public static int[] countZeroOnes (int arr[]) {
        int zeroCount = 0;
        int oneCount = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 0){
                zeroCount += arr[i];
            }else{
                oneCount += arr[i];
            }
        }
        int ans[] = {zeroCount, oneCount};
        return ans;
    }

    public static int unsortedElemnt (int arr[]) {
        for(int i=0; i<arr.length; i++){
            if(arr[i+1] <= arr[i]){
                return arr[i+1];
            }
        }
       return 1;
    }

    public static void swapElement (int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
       for(int i : arr){
            System.out.println(i);
       }
    }

    public static void intersectionElement (int arr1[], int arr2[]) {
        // for(int i=0; i<arr1.length; i++){
        //     for(int j=0; j<arr2.length; j++){
        //         if(arr1[i] == arr2[j]){
        //             System.out.println(arr1[i]);
        //         }
        //     }
        // }

        HashSet<Integer> set1 = new HashSet<>();
        for(int i=0; i<arr1.length; i++){
            set1.add(arr1[i]);
        }
        HashSet<Integer> set2 = new HashSet<>();
        for(int i=0; i<arr2.length; i++){
            set2.add(arr2[i]);
        }
        set1.retainAll(set2);
        System.out.println(set1);

        // HashSet<Integer> set = new HashSet<>();
        // for(int n : arr1){
        //     set.add(n);
        // }
        // for(int n : arr2){
        //     if(set.contains(n)){
        //         System.out.println(n);
        //         set.remove(n);
        //     }
        // }

    }

    public static void alternateElement (int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while (start < end) {
            System.out.print(arr[start] + " ");
            System.out.print(arr[end] + " ");
            start++;
            end--;
        }
        if(arr[start] == arr[end]){
            System.out.println(arr[start]);
        }
    }

    public static void main(String[] args) {
        int arr1[] = {1,2,3,4,4,5};
        int arr2[] = {4,5,6,5,6,7,8};
        
        intersectionElement(arr1, arr2);
    }
    
}
