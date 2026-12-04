// Date: 03.12.2026    

// Question: https://leetcode.com/problems/frequency-of-the-most-frequent-element/
// Note: It's more of a Sliding Window question than Hashing one.

import java.util.Arrays;

class MaximumPossibleFrequency {
    public static void main(String[] args){
        int[] nums = {1,2,4};
        // int[] nums = {1, 13, 4, 8};
        int k = 5;
        System.out.println(maxFrequency(nums, k));
    }
    public static int maxFrequency(int[] nums, int k) {            // Taken help
        Arrays.sort(nums);    // O(n log n)
        int left = 0;
        long currentSum = 0;     // holds the values of our current window's sum (use long to prevent integer overflow)
        int resultFreq = 1;
        currentSum += nums[left];

        for(int right = 1; right < nums.length; right++){
            currentSum += nums[right];

            // Now we need to check, whether the no. of operations we need to level our window is under the limit of k or not
            while ((long) nums[right] * (right - left + 1) - currentSum > k) { 
                currentSum -= nums[left];
                left++;
            }

            // If the no. of operations are under the limit
            resultFreq = Math.max(resultFreq, right - left + 1); 
        }
        return resultFreq;
    }
}
