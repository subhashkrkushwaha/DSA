package practis;

import java.util.HashMap;

public class ContainDublicateIII {
    public static boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

        int currentIn=0,previousIn=0;
        HashMap<Integer,Integer> map=new HashMap();
        for(int i=0;i<nums.length;i++){
            currentIn=i;
            if(map.containsKey(nums[i])){
                previousIn=map.get(nums[i]);
                int abs=currentIn-previousIn;
                if(abs < indexDiff && (nums[i] - nums[previousIn]) <= valueDiff){
                    return true;
                }
            }
        }
        return false;
    }
        public static void main(String[] args) {
        int[] nums= {1,2,3,1};
            System.out.println(containsNearbyAlmostDuplicate(nums,3,0));
    }
}
