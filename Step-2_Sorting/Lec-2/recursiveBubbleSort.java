// Date: 05.12.2026    

// Recursive bubble sort handles its outer passes by having a function call itself.

import java.util.Arrays;
import utils.swapHelper;

class recursiveBubbleSort {                        // TC: O(n^2)        SC: O(n)
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        int n = arr.length;
        bubble(arr, n);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    private static void bubble(int[] arr, int n) {
        if(n == 1) return;       // Base case: If the array has only one element, it is already sorted.
        boolean swapped = false;  // flag
        for(int j=0; j<n-1; j++){
            if(arr[j] > arr[j+1]){
                swapHelper.swap(arr, j, j+1);
                swapped = true;
            }
        }
        if(!swapped) return;      // If no swaps occurred in this pass, the array is sorted, and we can return.
        bubble(arr, n-1);        // Recursively call the function to sort the remaining elements.
    }
}
