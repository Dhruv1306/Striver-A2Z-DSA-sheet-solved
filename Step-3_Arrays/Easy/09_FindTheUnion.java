// Date: 08.12.2026    

// Question: https://www.geeksforgeeks.org/problems/union-of-two-sorted-arrays-1587115621/1

import java.util.ArrayList;

class FindTheUnion {
    public static void main(String[] args){
        int a[] = {1, 2, 3, 4, 5};                  // Both type of declaration of an array is correct
        int[] b = {1, 2, 3, 6, 7};
        ArrayList<Integer> arr = new ArrayList<>();
        arr = findUnion(a, b);
        System.out.print(arr);
    }
    public static ArrayList<Integer> findUnion(int a[], int b[]) {    // TC: O(n + m), where N and M are the lengths of a and b.    SC: O(1)
        ArrayList<Integer> arr = new ArrayList<>();
        int i=0, j=0;
        int temp;
        
        while(i < a.length && j < b.length){
            if(a[i] == b[j]){
                temp = a[i];
                i++;
                j++;
            } else if(a[i] < b[j]){
                temp = a[i];
                i++;
            } else {
                temp = b[j];
                j++;
            }
            
            if(arr.isEmpty() || arr.get(arr.size() - 1) != temp){
                arr.add(temp);
            }
        }
        
        // If array "a" still left with remaining elements, then add those directly.
        while(i < a.length){
            if(arr.isEmpty() || arr.get(arr.size() -1) != a[i]){
                arr.add(a[i]);
            }
            i++;
        }
        
        // If array "b" still left with remaining elements, then add those directly.
        while(j < b.length){
            if(arr.isEmpty() || arr.get(arr.size() -1) != b[j]){
                arr.add(b[j]);
            }
            j++;
        }
        
        return arr;
    }
}
