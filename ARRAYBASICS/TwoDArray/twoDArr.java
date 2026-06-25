package ARRAYBASICS.TwoDArray;

public class twoDArr {

    // public static void printMatrix (int arr[][]) {
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[i].length; j++){
    //             System.out.println(arr[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void rowWiseSum (int arr[][]) {
    //     for(int i=0; i<arr.length; i++){
    //         int sum = 0;
        //     for(int j=0; j<arr[i].length; j++){
        //         sum += arr[i][j];
        //     }
        //     System.out.println("Sum of row " + i + " = " + sum);
        // }
    // }

    // public static void columnWiseSum (int arr[][]) {
    //     for(int j=0; j<arr[0].length; j++){
    //         int sum = 0;
    //         for(int i=0; i<arr.length; i++){
    //             sum += arr[i][j];
    //         }
    //         System.out.println("Sum of col " + j + " = " + sum);
    //     }
    // }

    // public static void maximumElement (int arr[][]) {
    //     int MAX = Integer.MIN_VALUE;
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[i].length; j++){
    //             if(MAX < arr[i][j]){
    //                 MAX = arr[i][j];
    //             }
    //         }
    //     }
    //     System.out.println("Maximum Element" + " = " + MAX);
    // }

    // public static int[][] transposeOfMatrix (int arr[][]) {
    //     int n = arr.length;
    //     int a = arr[0].length;
    //     int transpose[][] = new int [a] [n];
    //     for(int i=0; i<n; i++){
    //         for(int j=0; j<a; j++){
    //             transpose[j][i] = arr[i][j];
    //         }
    //     }
    //     return transpose;
    // }

    // public static void printDiagonalElements (int arr[][]) {
    //     int sum = 0;
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[i].length; j++){
    //             if((i+j) == 2){
    //                 System.out.println(arr[i][j]);
    //             }
    //             // if(arr[i] == arr[j]){
    //             //     System.out.println(arr[i][j]);
    //             // }
    //         }
    //     }
    //     System.out.println("Sum of Diagonal Elements :" + sum);
    // }

    // public static void  searchElementInMatrix (int arr[] [], int target) {
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[i].length; j++){
    //             if(arr[i][j] == target){
    //                 System.out.println("arr[" + i + "][" + j + "] = " + arr[i][j] );
    //             }
    //         }
    //     }   
    // }

    // public static void  searchElementInMatrix (int arr[] [], int target) {
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[i].length; j++){
    //             if(arr[i][j] == target){
    //                 System.out.println("arr[" + i + "][" + j + "] = " + arr[i][j] );
    //             }
    //         }
    //     }   
    // }

    // public static boolean checkMatrixIsSymmetric (int arr[] []) {
    //     if(arr.length != arr[0].length){
    //         return false;
    //     }
    //     for(int i=0; i<arr.length; i++){
    //         for(int j=0; j<arr[0].length; j++){
    //             if(arr[i][j] != arr[j][i]){
    //                 return false;
    //             }
    //         }
    //     }
    //     return true;
    // }
    
    public static void spiralMatrix (int arr[][]) {
        int top = 0;
        int bottom = arr.length - 1;  //(3)
        int left = 0;
        int right = arr[0].length - 1;  //(3)
        while((top <= bottom) && (left <= right)){
            // TOP
            for(int i=left; i<=right; i++){
                System.out.println(arr[top][i]);
            }
            top++;
            // RIGHT
            for(int j=top; j<=bottom; j++){
                System.out.println(arr[j][right]);
            }
            right--;
            // BOTTOM
            if(top<=bottom){
                for(int i=right; i>=left; i--){
                    System.out.println(arr[bottom][i]);
                }
            }
            bottom--;
            // LEFT
            if(left<=right){
                for(int j=bottom; j>=top; j--){
                    System.out.println(arr[j][left]);
                }
            }
            left++;
        }
    }

    public static void main(String[] args) {

        int[][] arr = { {1, 2, 3}, 
                        {4, 5, 6}, 
                        {7, 8, 9} };
        
        spiralMatrix(arr);
        
    }
    
}
