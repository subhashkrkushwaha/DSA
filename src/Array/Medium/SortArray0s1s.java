package Array.Medium;


import javax.swing.plaf.SplitPaneUI;
import java.lang.reflect.Array;
import java.util.Arrays;
// vvi
//. Sort an Array of 0s, 1s, and 2s (Dutch National Flag Problem)
//Input: [2, 0, 2, 1, 1, 0] → Output: [0, 0, 1, 1, 2, 2]
// Time O(n) and space O(1)
public class SortArray0s1s {
    public static int[] dutchNationalFlag(int[] arr){
        int low=0,mid=0,high=arr.length-1;
        while (mid<=high){
            if(arr[mid]== 0){
                int tamp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=tamp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            }else {
             int tamp = arr[mid];
             arr[mid]=arr[high];
             arr[high]=tamp;
             high--;
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={2,0,2,1,1,0};
        dutchNationalFlag(arr);
        System.out.println(Arrays.toString(arr));
    }

}
