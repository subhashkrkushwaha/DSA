package Array.Hard;

/*Return the maximum product of any contiguous subarray.

📥 Input: nums = [2,3,-2,4]
📤 Output: 6 → (2×3)*/
//time complexity o(n) and space (1)
public class MaximumProductSubarray {
    public static void main(String[] args) {
        int[] arr={-2,-3,-4};
        int maxm=arr[0],ans=arr[0];
        int minim=arr[0];
        for(int i=1;i<arr.length;i++){
        int  curr=arr[i];
            if(curr < 0){
                int tem= maxm;
                maxm= minim;
                minim=tem;
            }
                maxm= Math.max(curr,maxm*curr);
                minim= Math.min(curr,minim* curr);
                ans = Math.max(maxm,ans);
        }
        System.out.println("The maximum product  = " +ans);
    }
}
