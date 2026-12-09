// Date: 07.12.2026    

// Question: https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/

/* Tip: You are only required to sort the unique values for the k, it does not matter what you leave beyond the returned k. Means, you don't need to worry about the elements after k.
    I needed to do in-place modification. So, maybe we can use 2-pointers approach
    Also, note that the given array is already sorted in ascending order
    Also, it does not matter what you leave beyond the returned k (hence they are underscores)
*/

import java.util.Arrays;

class removeDuplicatesFromSortedArray {          // TC: O(n)
    public static void main(String[] args){
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(nums));
        System.out.print(Arrays.toString(nums));
    }

    public static int removeDuplicates(int[] nums) {
        if(nums.length == 0) return 0;
        int k = 1;      // one variable to do the comparison with    // we aren't taking it as 0, cause the 1st element is at it's right position

        for(int i=1; i<nums.length; i++){     // one variable to traverse the loop 
            if(nums[i] != nums[i-1]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
