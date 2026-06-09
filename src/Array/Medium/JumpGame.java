package Array.Medium;

public class JumpGame {
    public static int totalJumps(int[] nums) {
        //Base Case
        // If array has only one element
        if(nums.length <= 1) {
            return 0;
        }
        int jumps = 0;
        int end = 0;
        int farthest = 0;
        // Traverse till second last index
        for(int i = 0; i < nums.length - 1; i++) {
            // Find farthest reachable index
            farthest = Math.max(farthest, i + nums[i]);
            // Current jump range finished
            if(i == end) {
                jumps++;
                // Update new jump boundary
                end = farthest;
            }
        }
        return jumps;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,1,1};
        System.out.println(totalJumps(nums));
    }
}
