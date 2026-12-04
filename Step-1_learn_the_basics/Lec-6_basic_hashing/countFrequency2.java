// Date: 28.11.2026    

// Question: https://leetcode.com/problems/count-elements-with-maximum-frequency/

import java.util.HashMap;
import java.util.Map;

class countFrequency2 {
    public static void main(String[] args){
        int[] nums = {1,2,2,3,1,4};
        System.out.println(maxFrequencyElements(nums));
    }
    public static int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> h = new HashMap<>();
        for(int i : nums){ h.put(i, h.getOrDefault(i,0) +1); }

        int sum = 0;
        int max = 0;
        for(Map.Entry<Integer, Integer> entry : h.entrySet()){
            int value = entry.getValue();
            if(value > max){
                sum = value;
                max = value;
            } else if(value == max) sum += value;
        }
        return sum; 
    }
}