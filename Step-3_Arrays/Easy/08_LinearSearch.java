// Date: 08.12.2026    

// Question: https://www.geeksforgeeks.org/problems/who-will-win-1587115621/1

// Used 2 different approaches:  Linear Search, Binary Search 
// Remember, Binary Search can only work on sorted arrays

class LinearSearch {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 6};
        // int[] arr = {2, 3, 4, 5, 6, 7, 8, 9};
        int k = 6;
        System.out.print(binarySearch(arr, k));
    }
    // Method-1  Linear Search             TC: O(n)
    /*public static int binarySearch(int[] arr, int k) {
        int result = -1;
        for(int i=0; i< arr.length; i++){
            if(arr[i] == k) result = i;
        }
        return result;
    }
    */
    
    // Method-2  Binary Search         TC: O(log n)   As the array is sorted, we can use Binary Search
    public static int binarySearch(int[] arr, int k) {       
        int left = 0;
        int right = arr.length-1;
        
        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] == k) return mid;
            else if(arr[mid] > k) right = mid-1;
            else left = mid+1;
        }
        return -1;
    }
}
