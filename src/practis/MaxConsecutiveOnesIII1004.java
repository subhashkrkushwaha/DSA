package practis;

public class MaxConsecutiveOnesIII1004 {
    public static int longestOnes(int[] nums, int k) {
        int ans=0,r=0,count;
        for(int i=0;i<nums.length;i++){
            r=0;
            int x=i;
            count=0;
            while( x < nums.length){
                if(nums[x]==0){
                    r++;
                    if(r > k){
                        break;
                    }
                }
                count++;
                x++;
            }
            ans=Math.max(ans,count);
        }
        return ans;
    }
    static void main(String[] args) {
        int[] nums = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 2;
        System.out.println(longestOnes(nums, k));
    }
}
