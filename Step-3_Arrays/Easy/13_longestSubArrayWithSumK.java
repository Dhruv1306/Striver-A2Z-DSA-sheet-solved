// Date: 08.12.2026    

// Question: https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1

// Note: You need to check whether the input contains only +ve values or both +ve & -ve values

import java.util.HashMap;

class longestSubArrayWithSumK {
    public static void main(String[] args){
        // int[] arr = {10, 5, 2, 7, 1, 12};
        int[] arr = {10, 5, 2, 7, 1, -10};
        int k = 15;
        System.out.print(longestSubarray(arr, k));
    }
    
    // Approach-1 : 'Sliding Window' is good for an array which contains only positive integers.
    /*public static int longestSubarray(int[] arr, int k) {
        int count = 0;
        int sum = 0; 
        int left = 0;
        for(int right=0; right<arr.length; right++){
            sum += arr[right];
            
            // If the current sum exceeds K, reduce the window from the left
            while (left <= right && sum > k) {
                sum -= arr[left];
                left++;
            }
            
            // Check if the current sum equals K
            if (sum == k) {
                // Update the maximum length found if the current sub-array is longer
                count = Math.max(count, right - left + 1);
            }
        }
        return count;
    }
    */

    // Approach-2 : When we have both +ve & -ve values in our input array
    // We're going to use PrefixSum & HashMap
    // In HashMap, we're going to store the prefixSum & it's index
    public static int longestSubarray(int[] arr, int k) {                  // Taken Help!!!
        HashMap<Integer,Integer> h = new HashMap<>();         // TC: O(n)    SC: O(n)
        int prefixSum = 0;
        int maxLength = 0;
        
        for(int i=0; i<arr.length; i++){
            prefixSum += arr[i];
            
            // Case 1: Subarray starts from index 0  || if our sum == k
            if(prefixSum == k) maxLength = i + 1;
            
            // Case 2: Otherwise check if previous prefix sum alredy exists in our HashMap
            if(h.containsKey(prefixSum - k)){    // It's like, total=200km  currently travelled = 120km , so check whether we have fuel for 80km or not. 
                int length = i - h.get(prefixSum - k);
                maxLength = Math.max(maxLength, length);
            }
            
            // Case 3: If our current prefixSum  doesn't exists, than store it
            if(!h.containsKey(prefixSum)) h.put(prefixSum, i);
        }
        return maxLength;
    }
}
