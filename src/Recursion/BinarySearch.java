package Recursion;

public class BinarySearch {
      public static int target(int[] arr,int targe,int start,int end){
          if(start <= end) {
              int mid = start + (end - start) / 2;
              if (arr[mid] == targe) {
                  return mid;
              }
              if (targe > mid) {
//                  start = mid;
                  return target(arr, targe, mid+1, end);
              } else if (targe < mid) {
//                  end = mid;
                  return target(arr, targe, start, mid-1);
              }
          }
          return  -1;
      }
    public static void main(String[] args) {
        int n=6;
        int arr[]={1,2,3,4,5,6,8,2};
        System.out.println( target(arr,94,0,arr.length-1));
    }
}
