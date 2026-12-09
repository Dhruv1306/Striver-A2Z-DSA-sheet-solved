// Date: 08.12.2026    

// Question: https://leetcode.com/problems/move-zeroes/

import java.util.Arrays;

class moveZerosToEnd {            // 2-pointer approach     // TC: O(n)     Slightly Taken Help!!!
    public static void main(String[] args){
        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);
        System.out.print(Arrays.toString(nums));
    }
    public static void moveZeroes(int[] nums) {
        int zeroIndex = 0;           // The non-zer elements, will get swapped with this index
        
        for(int i=0; i<nums.length; i++){          // "i" will find the non-zero elements
            if(nums[i] != 0){
                int temp = nums[i];               // swap
                nums[i] = nums[zeroIndex];
                nums[zeroIndex] = temp;
                zeroIndex++;                   // increment the zeroIndex 
            }
        }
    }
}
