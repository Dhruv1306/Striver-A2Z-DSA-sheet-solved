// Date: 04.12.2026    

// Question: https://www.geeksforgeeks.org/problems/merge-sort/1

// Merge sort : combining solved halves. It's a divide-and-conquer algorithm that usually uses recursion.
// It's stable & suitable for large dataset
import java.util.Arrays;

class mergeSort2 {
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        int l = 0;
        int r = arr.length - 1;
        mergeSort(arr, l, r);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }
    public static void mergeSort(int arr[], int l, int r){
        if(arr.length > 1){                 // if(l < r)   both cond works
            int mid = l + (r - l) / 2;
            int[] left = Arrays.copyOfRange(arr, l, mid + 1);          // These 2 steps are very imp. 
            int[] right = Arrays.copyOfRange(arr, mid + 1, r + 1);    // we should be careful of how we are putting the value.

            // Recursively sort the left & right halves
            mergeSort(left, 0, left.length-1);         // left array 
            mergeSort(right, 0, right.length-1);    // right array

            // Merge the two sorted halves
            merge(arr, left, right);
        }
    }
    private static void merge(int[] arr, int[] left, int[] right) {
        int i=0, j=0, k=0;        // "i" for left halve,  "j" for right halve,  "k" for the original array

        // Merge two sorted arrays
        while(i < left.length && j < right.length){
            if(left[i] <= right[j]){          // Use `<=` instead of `<` ,so equal elements preserve their relative order (making merge sort stable).
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        // If there are remaining elements in the left halve, copy them directly to the final array
        while(i < left.length){
            arr[k] = left[i];
            i++;
            k++;
        }

        // If there are remaining elements in the right halve, copy them directly to the final array
        while(j < right.length){
            arr[k] = right[j];
            j++;
            k++;
        }
    }
}
