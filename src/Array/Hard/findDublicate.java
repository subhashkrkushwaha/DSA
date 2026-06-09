package Array.Hard;

public class findDublicate {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,5};
        int n = nums.length;
        int sum =0;
        int slow=0;
        int fast=0;
        do{
            slow=nums[slow];
            fast=nums[nums[fast]];
        }while (slow != fast);
        // Phase 2: Find Cycle Entry
        slow = nums[0];
      while (slow != fast){
          slow = nums[slow];
//          fast= nums[fast];
      }
        System.out.println(slow);
    }
}
