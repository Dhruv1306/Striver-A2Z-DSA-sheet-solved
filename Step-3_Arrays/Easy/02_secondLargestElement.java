// Date: 05.12.2026    

// Question: https://www.geeksforgeeks.org/problems/second-largest3735/1

class secondLargestElement {
    public static void main(String[] args){
        int[] arr = {12, 35, 1, 10, 34, 1};
        System.out.print(getSecondLargest(arr));
    }

    private static int getSecondLargest(int[] arr) {
        int max = arr[0];
        int secondMax = -1;
        for(int i=1; i<arr.length; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            }
            if(arr[i] > secondMax && arr[i] < max){
                secondMax = arr[i];
            }
        }
        return secondMax;
    }
}
