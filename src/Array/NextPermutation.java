package Array;
import java.util.Arrays;
import java.util.Collections;

// return lexicographically next time ( O(n) ane space O(1)
public class NextPermutation {

 public static int[] nextPermutation(int[] nums) {
     //find pivot
     int pivot =-1;
     for(int i=nums.length-2;i>=0;i--){
         if(nums[i] < nums[i+1]){
             pivot=i;
             break;
         }
     }
     if(pivot == -1){
         //reverse array
         int i=0,j=nums.length-1;
       while(i<j){
           int temp=nums[i];
           nums[i]=nums[j];
           nums[j]=temp;
           i++;
           j--;
       }

     }
//     next large number and Swap
     for(int j=nums.length-1;j>pivot;j--){
         if( nums[j] > nums[pivot]){
             int temp=nums[pivot];
             nums[pivot]=nums[j];
             nums[j]=temp;
             break;
         }
     }
     // reverse all element after pivot
     int i = pivot+1;
     int j= nums.length-1;
     while(i<j){
         int temp=nums[i];
         nums[i]=nums[j];
         nums[j]=temp;
         i++;
         j--;
     }
     return nums;
   }

    public static void main(String[] args) {
        int arr[]={1,2,3};
        System.out.println(Arrays.toString(nextPermutation(arr)));
    }
}
