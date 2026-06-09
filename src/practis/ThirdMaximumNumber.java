package practis;

public class ThirdMaximumNumber {
    public static int thirdMax(int[] nums) {
        long fm = Long.MIN_VALUE, sm = Long.MIN_VALUE, tm = Long.MIN_VALUE;
        for (int num : nums) {
            if (num == fm || num == sm || num == tm)
                continue;
            if (fm < num) {                       // first max
                tm = sm;
                sm = fm;
                fm = num;
            } else  if (sm < num) {                 // second max
                tm = sm;
                sm = num;
            } else if (tm < num ) {                // third  max
                tm = num;
            }
        }
            return (int)fm;
    }
    public static void main(String[] args) {
    int[] nums = {2,2,3,1};
        System.out.println(thirdMax(nums));
    }
}
