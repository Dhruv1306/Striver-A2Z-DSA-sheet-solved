// Date: 05.12.2026    

// Question: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/description/

/*
1. If there is only one break in the flow (like [3,4,5,1], here, we get 1 after 5 instead of an increasing order. So, here, we get only 1 break).
    But, if we have something like [3,4,1,5,2]. Here, we've 2 breaks after 4 & after 5. 
    Even, if we rotate it, it cannot be sorted.
Therefore, if we get more than 1 break in the flow, it can't be sorted.

2. Even, if we have only one break, we also need to make sure that the last element should be smaller than the first element, otherwise, we can't maintain our flow after rotation.
*/

class isArraySorted { 
    public static void main(String[] args){              // Taken Help!!!
        int[] arr = {3,4,5,1,2};
        System.out.print(check(arr));
    }
    public static boolean check(int[] nums) {             // TC: O(n)     SC: O(1)
        int n = nums.length; 
        int b = 0;   // It shouldn't be more than 1      // B represents "break".
        for(int i=1; i<n; i++){
            if(nums[i] < nums[i-1]) b++;
        }
        if(b > 1) return false;
        if(b == 1 && nums[n-1] > nums[0]) return false;     // Rotation boundary condition

        return true;
    }
}
