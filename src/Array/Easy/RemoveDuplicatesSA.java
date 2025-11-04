package Array.Easy;
//Remove Duplicates from a Sorted Array

public class RemoveDuplicatesSA {
    public static void main(String[] args) {
        int arr[]={1,2,3,3,3,4,4,5,6,6,6};
        int ans[]=new int[arr.length];
        int first=0;
        for (int i=1; i < arr.length; i++){
            if( arr[first] !=  arr[i]){  //arr[first] < arr[i]  remove this condition because Array is sorted
                arr[++first] = arr[i];
            }
        }
        for (int i=0;i<=first;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
