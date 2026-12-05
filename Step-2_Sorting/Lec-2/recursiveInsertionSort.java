// Date: 05.12.2026    

// We need to recursively sort the first n - 1 elements, and then insert the last element into its correct position.

import java.util.Arrays;

class recursiveInsertionSort {
    public static void main(String[] args){
        int[] arr = {4, 1, 3, 9, 7};
        // int[] arr = {20, 2, 12, 6, 25};
        int n = arr.length;
        insertion(arr, n);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    private static void insertion(int[] arr, int n) {
        if(n == 1) return;     // Base case: If there is only one element, then the array is already sorted

        insertion(arr, n-1);     // Recursive call

        int key = arr[n-1];
        int j = n-2;

        while(j >= 0 && arr[j] > key){
            arr[j+1] = arr[j];
            j--;
        }
        arr[j+1] = key;     
    }
}
