// Date: 05.12.2026    

// Question: https://www.geeksforgeeks.org/problems/bubble-sort/1
// Theory: https://takeuforward.org/data-structure/bubble-sort-algorithm/
// YT video: https://www.youtube.com/shorts/52np8CXLmJ0

// Bubble sort: Repeatedly compares adjacent numbers, move the larger one step-by-step to the right, like bubbles rising to the top. 
// The essence of Bubble sort is repeated pair-wise comparison that slowly push the bigger number towards the back.
// We uses two for-loops

import java.util.Arrays;
import utils.swapHelper;

class bubbleSort {                                   // TC: O(n^2)      SC: O(1)
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        bubble(arr);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    private static void bubble(int[] arr) {
        int n = arr.length;
        for(int i=0; i<=n-1; i++){
            boolean swapped = false;            // flag  (If no swaps happen, means the array is already sorted, so we don't need to iterate further.)
            for(int j=0; j<n-i-1; j++){
                if(arr[j] > arr[j+1]){
                    swapHelper.swap(arr, j, j+1);
                    swapped = true;
                }
            }
            if(!swapped) break;   // Means the last iteration was clean & now the array is already sorted, so no need to iterate further.
        }
    }
}
/* Note: Bubble Sort is In-place Sorting and also Stable Algorithm.
        In-place Sorting: Not taking any extra space
        Stable Algorithm: Order Precedence not follow if 2 same elements here.
*/