package practis;

public class MinimumSizeSubarraySum {

    public static
    int minSubArrayLen(int target, int[] nums) {

        int sum=0,count=0,mini=0;
        for(int i=0,j=0;i<nums.length;i++){
            sum +=nums[i];
            if(sum < target){
                count++;
            }else if(sum > target){
                count--;
                sum-=nums[j];
                j++;
            }
            if( sum == target){
                mini= Math.min(mini,count);
                sum-=nums[j];
                j++;
            }
        }
        return mini;
    }

    public static void main(String[] args) {
    int target = 7;int[] nums = {2,3,1,2,4,3};
        System.out.println(minSubArrayLen(target, nums));
    }
}
