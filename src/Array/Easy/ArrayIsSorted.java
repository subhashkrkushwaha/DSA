package Array.Easy;

//Given an array of integers, determine whether the array is sorted in non-decreasing (ascending) order.
//Input: [1, 2, 2, 3, 4] → Output: true
public class ArrayIsSorted {

    public static boolean isSorted(int[] arr){
        for (int i=0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }
        return  true;
    }
    public static void main(String[] args) {
        int arr[]={1,2,2,3,4,8};
        System.out.println(isSorted(arr));
    }
}
