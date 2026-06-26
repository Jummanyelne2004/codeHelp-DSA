package ARRAYS.Arraypart2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class array {

    public static void reverseArray (int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            // int temp = arr[start];
            // arr[start] = arr[end];
            // arr[end] = temp;

            arr[start] = arr[start]+arr[end];
            arr[end] = arr[start]-arr[end];
            arr[start] = arr[start]-arr[end];

            start++;
            end--;
        }
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public static void shiftElementBy1 (int arr[]) {
        int size = arr.length-1;
        int temp = arr[size];
        for(int i=size; i>0; i--){
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public static void extAlternateElement (int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while (start < end) {
            System.out.print(arr[start] +" ");
            System.out.print(arr[end] +" ");
            start++;
            end--;
        }
        if(start == end){
            System.out.print(arr[start]);
        }
    }

    public static void modeOfArray (int arr[]) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int i : arr){
           freq.put(i, freq.getOrDefault(i, 0)+1);
        }

        
        // for(int key : freq.keySet()){
        //     System.out.println(key + " : " +freq.get(key));
        // }

        int maxfreq = -1;
        int maxFreqKey = -1;
        for(int key : freq.keySet()){
            // System.out.println(key);  //key
            // System.out.println(freq.get(key));   //values
            int currKey = key;
            int currKeyFreq = freq.get(key);
            if(currKeyFreq > maxfreq){
                maxfreq = currKeyFreq;
                maxFreqKey = currKey;
            }
        }
        // System.out.println(maxFreqKey);
        // return maxFreqKey;
    }

    public static void getHighLowFreqency (int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i : arr){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        // for(int key : map.keySet()){
        //     System.out.println(key + " : " + map.get(key));
        // }

        int maxFreq = Integer.MIN_VALUE;
        int maxFreqKey = -1;

        for(int key : map.keySet()){
            int currKey = key;
            int currKeyFreq = map.get(key);
            if(currKeyFreq > maxFreq){
                maxFreq = currKeyFreq;
                maxFreqKey = currKey;
            }
        }
        System.out.println("max freq : " + maxFreqKey);
        int minFreq = Integer.MAX_VALUE;
        int minFreqKey = -1;

        for(int key : map.keySet()){
            int currKey = key;
            int currKeyFreq = map.get(key);
            if(currKeyFreq < minFreq){
                minFreq = currKeyFreq;
                minFreqKey = currKey;
            }
        }
        System.out.println("min freq : " + minFreqKey);
    }

    public static Set<Integer> unionOfArray (int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : arr1){
            set.add(i);
        }
        HashSet<Integer> set2 = new HashSet<>();
        for(int i : arr2){
            set2.add(i);
        }
        set.addAll(set2);
        return set;
    }


    public static void main(String[] args) {
        
        int arr[] = {1,2,3,4,5,6,7};
        getHighLowFreqency(arr);
    }
    
}
