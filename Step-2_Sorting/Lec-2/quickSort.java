// Date: 04.12.2026    

// Question: https://www.geeksforgeeks.org/problems/quick-sort/1
// YT video: https://www.youtube.com/shorts/MeBYqiehwyQ
// Avg case TC: O(n log n)
// Worst case TC: O(n^2)

// Walk through: Find the right place for "pivot element" -> Traverse the whole array And then elements that are smaller than pivot element are kept on the LHS and elements that are larger, are kept on the RHS 

import java.util.Arrays;
import utils.swapHelper;

class quickSort {
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        int low = 0;                        // start index
        int high = arr.length - 1;         // end index
        quick(arr, low, high);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    public static void quick(int[] arr, int low, int high) {
        if(low < high){
            // find the right place for the pivot 
            int pivotIndex = partition(arr, low, high);     // this pivot will get at it's right index after calculation

            // Now, recursively call quickSort on the LHS & RHS
            quick(arr, low, pivotIndex - 1);
            quick(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        // Let's set the last element as pivot
        int pivot = arr[high];       

        int i=low-1;            // We'll initialize 2 variable and iterate over the array
        for(int j=low; j<=high-1; j++){
            if(arr[j] <= pivot){
                i++;                          // increment i
                swapHelper.swap(arr, i, j);   // and then swap i & j's value
            }
        }
        // Now, swap the pivot to it's correct position
        swapHelper.swap(arr, i+1, high);

        // Then, return the index of pivot
        return i+1; 
    }
}
