// Date: 05.12.2026    

// Question: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/0

class largestElement {
    public static void main(String[] args){            // TC: O(n)     SC:O(1)
        int[] arr = {1, 8, 7, 56, 90};
        System.out.print(largest(arr));
    }
    public static int largest(int[] arr) {
        int result = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i] > result) result = arr[i];
        }
        return result;
    }
}
