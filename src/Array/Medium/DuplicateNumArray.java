package Array.Medium;


import java.util.HashSet;

//Input: [1, 3, 4, 2, 2] → Output: 2   O(n) time   and O(1)space complexity
public class DuplicateNumArray {
    public static void main(String[] args) {
         int[] arr={1,3,4,5,6,7,8,9,8,2};
//        int[] arr = {1, 3, 4,5, 2, 2};

        // Using Floyd's Cycle Detection    O(n) time   and O(1)space complexity
        int slow=arr[0];
        int fast=arr[0];
        // Step 1: Detect cycle
        do {
            slow= arr[slow];
            fast = arr[arr[fast]];
        }while (slow != fast);
        // Step 2: Find entry point (duplicate)
        slow=arr[0];
        while (slow != fast){
            slow=arr[slow];
            fast = arr[fast];
        }
        System.out.println("Duplicate value: " + slow);

//        O(n) time   and O(n)space complexity
/*        HashSet<Integer> s = new HashSet<>();
        for(int i=0;i< arr.length;i++){
            if(s.contains(arr[i])){
                System.out.println("Duplicate value "+ arr[i]);
            }
            s.add(arr[i]);
        }*/

//        O(n) time   and O(1)space complexity // Sorting Array
/*         for(int i=0;i< arr.length;i++){
             if(arr[i] == arr[i+1]){
                 System.out.println("Duplicate value "+ arr[i+1]);
                 return;
             }
         }*/
    }
}
