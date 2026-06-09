package Array.Medium;

import java.util.HashMap;

//arr = [2,7,11,15], target = 9 → Output: [2,7] and return index
/*Time Complexity: O(n)
Space Complexity: O(n) (for hash map)*/
public class PairGivenSum {
    public static void main(String[] args) {
        int[] arr={-2,7,3,2,11,7};
        int target =10,start=0,end=0,sum=0,exit=0;

        //Brute force
/*        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                sum = arr[i]+arr[j];
                if(sum== target){
                    start=i;
                    end=j;
                }
                sum=0;
            }
        }*/

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            exit = target-arr[i]; // the number we need to form target sum
            if(map.containsKey(exit)){
                start=map.get(exit);
                end=i;
                break;
            }
            map.put(arr[i],i);
        }
        sum=arr[start]+arr[end];
        System.out.println("["+start+","+end+"]   "+sum);
    }
}
