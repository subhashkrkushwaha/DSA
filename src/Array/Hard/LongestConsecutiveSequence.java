package Array.Hard;

import java.util.HashSet;
//Longest Consecutive Sequence Input:
//nums = [100,4,200,1,3,2] Output:4
public class LongestConsecutiveSequence{
    public static int longestConsecutive(int[] nums){
        HashSet<Integer> set=new HashSet<>();
        // Put all elements into set
        for(int num : nums){
            set.add(num);
        }
        int longest=0;
        for(int num:set){
            //start sequence
            if(!set.contains(num-1)){
                int currentN=num;
                int count=1;
                while(set.contains(currentN+1)){
                    currentN++;
                    count++;
                }
                longest= Math.max(longest,count);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        int[] nums = {100,4,200,1,3,2};
        System.out.println(nums.length);
        System.out.println(longestConsecutive(nums));
    }
}