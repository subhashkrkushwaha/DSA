package practis;

import java.util.Arrays;
import java.util.HashMap;

public class some {
        public static int[] twoSum(int[] nums, int target) {
            int n = nums.length;
            HashMap<Integer,Integer> map=new HashMap<>();
            for(int j=0;j<n;j++){
                int compliment=target-nums[j];
                        if(map.containsKey(compliment)){
                            return new int[]{map.get(compliment),j};
                        }
                        map.put(nums[j],j);
            }
            return new int[] {};
        }
    public static void main(String args[]){
           int[] nums=new int[]{3,3};
           int target=6;
        System.out.println(Arrays.toString(twoSum(nums,target)));
    }
}
