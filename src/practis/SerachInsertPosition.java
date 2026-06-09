package practis;

public class SerachInsertPosition {
    public  static int searchInsert(int[] nums, int target) {
        int start=0,end=nums.length-1,mid=0;

        while(start<=end){
            mid=start + (end-start)/2;
//            if(target > nums[start] && target < nums[mid] ){
//
//                return mid;
//                // when insert element in start
//            }else
                if (target < nums[start]){
                return start;
                // when insert element in end
            }else if(target > nums[end]){
                return end+1;
            }

            if(target < nums[mid]){
                end=mid;
            }else if(target > nums[mid]){
                start=mid+1;
            }else if(target == nums[mid]){
                return mid;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
       int[]  nums ={1,3,5,6};
       int target=2;
        System.out.println(searchInsert(nums,target));
    }
}
