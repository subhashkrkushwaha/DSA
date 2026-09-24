package practis;

public class MinimumSizeSubarraySum {

    public static int minSubArrayLen(int target, int[] nums) {
        int sum=0,count=0,mini=0;
        for(int i=0;i<nums.length;i++){
            count=0;
            sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                count++;
                if(sum == target){
                    if(mini == 0){
                        mini=count;
                    }else {
                        mini = Math.min(mini, count);
                    }
                }
            }
        }
        return mini;
    }

    public static void main(String[] args) {
//    int target = 7;int[] nums = {2,3,1,2,4,3};
        int target = 4;int[] nums = {1,4,4};
        System.out.println(minSubArrayLen(target, nums));
        
    }
}
