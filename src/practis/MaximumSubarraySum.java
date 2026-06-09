package practis;

public class MaximumSubarraySum {
    public int maxSubArray(int[] nums) {
        int sum=0, s=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum >= 0){
                s=Math.max(sum,s);
            }else{
                sum=0;
            }
        }
        if(nums.length <= 1){
            return nums[0];
        }
        return s;
    }
    public static void main(String[] args) {

    }
}
