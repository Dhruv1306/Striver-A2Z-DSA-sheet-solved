// Date: 05.12.2026    

// Question: https://www.geeksforgeeks.org/problems/insertion-sort/1
// Theory: http://takeuforward.org/blogs/data-structure-and-algorithm/sorting/insertion-sort-algorithm
// YT video: https://youtu.be/JSEk1vr3IAU

// In insertion sort, we consider the 1st element already sorted, so we start iterating from the 2nd element.

import java.util.Arrays;

class insertionSort {                 // TC: O(n^2)       SC: O(1)
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        insertion(arr);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    private static void insertion(int[] arr) {
        int n = arr.length;
        for(int i=1; i<n; i++){             // we consider the element at 0th index to be already sorted
            int key = arr[i];
            int j = i-1;
            
            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
}

// Note: Insertion Sort is In-place Sorting and also Stable Algorithm.
// In-place Sorting: Not taking any extra space
// Stable Algorithm: Order Precedence not follow if 2 same elements here.