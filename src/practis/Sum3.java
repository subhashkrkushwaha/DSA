package practis;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class Sum3 {
    public static List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList();

        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> list = new ArrayList();
                        list.add(nums[i]);
                        ans.add(list);
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
     int[] nums ={-1,0,1,2,-1,-4};
        System.out.println(Arrays.toString(nums));
    }
}
