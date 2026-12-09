// Date: 08.12.2026    

// Question: https://leetcode.com/problems/missing-number/

/* We are going to use 4 different approaches to minimize the complexity.
    1. sorting : TC: O(n log n)    SC: O(log n)
    2. HashMap : TC: O(n)    SC: O(n)
    3. Gauss Formula: TC: O(n)    SC: O(1)    ->    Calculate the sum of first and natural numbers And also the actual sum of our array. Their difference is our answer.
    4. Bitwise XOR : TC: O(n)    SC: O(1)
*/

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class missingNumberInAnArray {
    public static void main(String[] args){
        // int[] nums = {3,0,1};
        int[] nums = {0,1};
        System.out.print(missingNumber(nums));
    }

    // Approach-1      Sorting
    /*public static int missingNumber(int[] nums) {
        Arrays.sort(nums);        // TC: O(n log n)    SC: O(log n)
        int x = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] != x) return i;
            x++;
        }
        return nums.length;     // This handles the case where the missing number is 'nums.length'
    }
    */

    // Approach-2     HashMap
    /*public static int missingNumber(int[] nums) {
        Map<Integer,Integer> h = new HashMap<>();
        for(int i : nums){ h.put(i, h.getOrDefault(i,0) + 1); }

        for(int i=0; i<nums.length; i++){
            if(!h.containsKey(i)) return i;
        }
        return nums.length;     // This handles the case where the missing number is 'nums.length'
    }
    */

    // Approach-3     Gauss Formula
    public static int missingNumber(int[] nums) {
        int n = nums.length;

        // Calculate the sum of the first 'n' natural numbers (0 to n) using the formula: n * (n + 1) / 2
        int sum = (n * (n + 1)) / 2;

        // Initialize a variable to hold the sum of the elements in the input array
        int arrSum = 0;

        // Iterate through the input array to calculate the sum of its elements
        for (int i = 0; i < nums.length; i++) {
            arrSum += nums[i];
        }
        return sum - arrSum;
    }


    // Approach-4     Bitwise XOR 
    /*public static int missingNumber(int[] nums) {
        int n = nums.length;

        // Initialize a variable to hold the result of XOR operations
        int ans = 0;

        // Perform XOR for all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            ans = ans ^ i; // XOR with each number in the range [1, n]
        }

        // Perform XOR for all numbers present in the input array
        for (int i = 0; i < n; i++) {
            ans = ans ^ nums[i]; // XOR with each number in the array
        }
        return ans;
    }
    */
}

// In XOR:
// 1 & 1  ||  0 & 0    -> 0
// 1 & 0  ||  0 & 1    -> 1