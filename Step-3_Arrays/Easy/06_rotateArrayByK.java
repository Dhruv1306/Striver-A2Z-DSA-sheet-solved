// Date: 08.12.2026    

// Question: https://leetcode.com/problems/rotate-array/description/

import java.util.Arrays;
import utils.reverseHelper;

class rotateArrayByK {               // Taken Help!!!
    public static void main(String[] args){
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        rotate(nums, k);
        System.out.print(Arrays.toString(nums));
    }
    public static void rotate(int[] nums, int k){
        int length = nums.length - 1;
        if (nums == null || nums.length == 0) return;   // check

        int n = nums.length;
        k = k % n;                  // Edge case where k > n
        if(k == 0) return;         // Means, no rotation needed, cause after rotating k times, our array will still be similar to the original array.

        // Reverse the entire array    // T.C = O(n)
        reverseHelper.reverse(nums, 0, length);

        // Reverse first k elements    // T.C = O(k)
        reverseHelper.reverse(nums, 0, k-1);   // "k-1"  because of 0 based indexing

        // Reverse remaining n-k elements    // T.C = O(n-k)
        reverseHelper.reverse(nums, k, length);
    }
}
// Time Complexity: O(n), since each element is visited at most twice across the reversals.
// Space Complexity: O(1), modifying nums directly with only a few index variables.
// This is In-place solution