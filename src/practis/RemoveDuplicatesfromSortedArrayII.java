package practis;

import java.util.Arrays;

public class RemoveDuplicatesfromSortedArrayII {
    public static int removeDuplicates(int[] nums) {
        if (nums.length < 2) {
            return nums.length;
        }
        int j = 2;
        for (int i = 2; i < nums.length; i++) {
            if(nums[i] != nums[j-2]){
                nums[j++]=nums[i];
            }
        }
        return j;
   }
    public static void main(String[] args) {
//    int[] nums = {1,1,1,2,2,3};
    int[] nums = {0,0,1,1,1,1,2,3,3};
        System.out.println(removeDuplicates(nums));
    }
}
