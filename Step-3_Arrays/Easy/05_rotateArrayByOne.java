// Date: 07.12.2026    

// Question: https://www.geeksforgeeks.org/problems/cyclically-rotate-an-array-by-one2614/1

import java.util.Arrays;

class rotateArrayByOne {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        rotate(arr);
        System.out.print(Arrays.toString(arr));
    }
    public static void rotate(int[] arr){
        int temp = arr[arr.length-1];   // last element
        for(int i=arr.length-2; i>=0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = temp;
    }
}
// TC: O(n)     SC: O(1)