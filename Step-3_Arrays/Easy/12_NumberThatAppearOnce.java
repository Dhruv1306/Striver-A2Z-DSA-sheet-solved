// Date: 08.12.2026    

// Question: https://takeuforward.org/practice/dsa/count-all-digits-of-a-number

// 1. HashMap : TC: O(n)    SC: O(n)
// 2. XOR     : TC: O(n)    SC: O(1)

class NumberThatAppearOnce {
    public static void main(String[] args){
        int[] nums = {4,1,2,1,2};
        System.out.print(singleNumber(nums));
    }

    // Method-1      HashMap
    /*public int singleNumber(int[] nums) {
        int result = 0;
        Map<Integer,Integer> h = new HashMap<>();
        for(int i : nums){ h.put(i, h.getOrDefault(i,0) +1); }

        for(Map.Entry<Integer,Integer> entry : h.entrySet()){
            int val = entry.getValue();
            int key = entry.getKey();

            if(val == 1) result = key;
        }
        return result;
    }
    */
    
    // Method-2      Bitwise XOR
    public static int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }
}

// In XOR:
// 1 & 1  ||  0 & 0    -> 0
// 1 & 0  ||  0 & 1    -> 1