// Date: 04.12.2026    

// YT video: https://www.youtube.com/shorts/QFrgq60Y6mw

// Merge sort : combining solved halves. It's a divide-and-conquer algorithm that usually uses recursion.
// It's stable & suitable for large dataset
import java.util.Arrays;

class mergeSort {                   // TC: O(n log n)    SC: O(n)
    public static void main(String[] args){
        // int[] arr = {4, 1, 3, 9, 7};
        int[] arr = {20, 2, 12, 6, 25};
        merge(arr);
        System.out.print(Arrays.toString(arr));    // This method converts an array into a human-readable string format.
    }

    private static void merge(int[] arr) {
        if(arr.length > 1){
            int mid = arr.length / 2;
            int[] left = Arrays.copyOfRange(arr, 0, mid);   // This method copies a specific range of elements from an existing array into a brand-new array.  // "0" is included, "mid" is excluded.
            int[] right = Arrays.copyOfRange(arr, mid, arr.length);

            //Recursively sort the left & right halves
            merge(left);
            merge(right);

            // merge the two sorted halves
            merging(arr, left, right);
        }
    }

    private static void merging(int[] arr, int[] left, int[] right) {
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
