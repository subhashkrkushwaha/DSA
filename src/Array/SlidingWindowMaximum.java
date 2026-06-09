package Array;

import java.util.Arrays;

public class SlidingWindowMaximum {
    public static int[] findSlidingWindow(int[] nums, int k) {
        // O(n)
//        time complexity O(n+K)
        int j,r;
        int max=-1;
        for(int i=0;i<=nums.length-k;i++){
            r=i;j=0;
              while (j<k ){
                 max=Math.max(max,nums[r]);
                 r++;
                 j++;
              }
              nums[i]=max;
        }
       int i=0;
        while ( i<=nums.length-k){
            System.out.print(nums[i]+" ");
            i++;
        }
        //
        return  nums;
    }
    public static void main(String[] args) {
        int[] num={1,3,-1,-3,5,3,6,7};
        int k=3;
        System.out.println(Arrays.toString(findSlidingWindow(num,k)));
    }
}
