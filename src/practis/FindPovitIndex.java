package practis;

public class FindPovitIndex {
    public static int pivotIndex(int[] nums) {
        int left=1,right=nums.length-1;
        int lefts=nums[0],rights=nums[right];
        while(left < right){
            if(lefts < rights ){
                lefts+=nums[left++];
            }else{
                rights+=nums[--right];
            }
            if(lefts == rights){
                return nums[--left];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
//        int[] nums = {1,7,3,6,5,6};
        int[] nums ={1,2,3};
        System.out.println(nums.length/2);
        System.out.println(pivotIndex(nums));
    }
}
