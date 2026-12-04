// Date: 28.11.2026    

// Question: https://www.geeksforgeeks.org/problems/frequency-of-array-elements-1587115620/1

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

class countFrequency {
    public static void main(String[] args){
        int[] arr = {2,3,2,3,5};
        // ArrayList<Integer> a = new ArrayList<>();   // we can make an ArrayList 
        // a = frequencyCount(arr);                   // put the result of the function in it
        // System.out.print(a);                      // Then, print that ArrayList
        System.out.println(frequencyCount(arr));    // OR, we can directly print the result. 
    }
    public static ArrayList<Integer> frequencyCount(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int i = 0; i < arr.length; i++) {  // Creating n positions that initially contains 0
            result.add(0);
        }
        
        Map<Integer,Integer> h = new LinkedHashMap<>();
        for(int i : arr){ h.put(i, h.getOrDefault(i,0)+1); }
        
        // for(Map.Entry<Integer,Integer> entry : h.entrySet()){
        //     result.set(entry.getKey() - 1, entry.getValue());  // Set() method needs those indices to be present, otherwise it'll show error.
        // }
        
        for(int k : h.keySet()){                 // can use either of the loop way
            result.set(k-1, h.get(k));
        }
        return result;
    }
}

/* NOTE : In an ArrayList, Indexes stars from 0 
        BUT, Numbering (as in a HashMap) starts from 1. 
*/