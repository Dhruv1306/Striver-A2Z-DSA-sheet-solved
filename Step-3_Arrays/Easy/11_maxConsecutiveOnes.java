// Date: 08.12.2026    

// Question: https://leetcode.com/problems/max-consecutive-ones/

class maxConsecutiveOnes {
    public static void main(String[] args){
        int[] nums = {1,1,0,1,1,1};
        System.out.print(findMaxConsecutiveOnes(nums));
    }
    public static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, max = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != 1){
                count = 0;
            } else{
                count++;
            }

            if(count > max) max = count;
        }
        return max;
    }
}
