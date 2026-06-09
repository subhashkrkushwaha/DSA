package practis;

import java.util.Arrays;
import java.util.HashSet;

public class IntersectionOfTwoArrays {
    public static int[] intersection(int[] nums1, int[] nums2) {


        HashSet<Integer> set1= new HashSet();
        HashSet<Integer> set2= new HashSet();

        for(int i=0;i<nums1.length;i++){
            if(!set1.contains(nums1[i])){
                set1.add(nums1[i]);
            }
        }
        for(int j=0;j<nums2.length;j++){
            if(set1.contains(nums2[j]) && !set2.contains(nums2[j]) ){
                set2.add(nums2[j]);
            }
        }
        int n = set2.size();
        int[] ans = new int[n];
        int index=0;
        for (int num : set2) {
            ans[index++] = num;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums1 = {1,2,2,1}, nums2 = {2,2};
        System.out.println(Arrays.toString(intersection(nums1,nums2)));
    }
}
