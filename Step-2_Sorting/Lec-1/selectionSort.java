// Date: 04.12.2026    

// Question: https://www.geeksforgeeks.org/problems/selection-sort/1
// Theory: https://takeuforward.org/sorting/selection-sort-algorithm/
// YT video: https://youtu.be/Nd4SCCIHFWk

import java.util.Arrays;

class selectionSort {             // TC: O(n^2);
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        selection(arr);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }
    public static void selection(int[] arr) {
        for(int i=0; i<arr.length; i++){
            int last = arr.length - i - 1;      // last represents the "last index" to which the value will get swapped
            int max = getMaxIndex(arr, 0, last);       // max represents the "max value" index
            swap(arr, max, last);
        }
    }
    public static int getMaxIndex(int[] arr, int start, int end){
        int maxIndex = 0;
        for(int i=start; i<=end; i++){
            if(arr[i] > arr[maxIndex]) maxIndex = i;
        }
        return maxIndex;
    }
    public static void swap(int[] arr, int max, int last){
        int temp = arr[max];
        arr[max] = arr[last];
        arr[last] = temp;
    }
}

/* Note: Selection Sort is an In-place Sorting, but not Stable Algorithm.
        In-place Sorting: Not taking any extra space
        Stable Algorithm: Order Precedence not follow if 2 same elements here.
*/ 