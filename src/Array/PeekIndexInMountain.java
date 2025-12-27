package Array;

public class PeekIndexInMountain {
    public static void main(String[] args) {
        int[] arr = {0,3,8,9,8,7,6,5,2};
        int mountain = arr[0];
        int start=1,end=arr.length-2;
        int mid=start+(end-start)/2;
        //time complexity O(log n)
        while(start<end){
            mid=start+(end-start)/2;

            if(arr[mid-1] < arr[mid] && arr[mid] > arr[mid+1] ){
                System.out.println(mid);
                System.out.println(arr[mid]);
            }
            if(arr[mid] < arr[mid+1]){
                // increasing part → move right
                start=mid+1;
            }else{
                // decreasing part → move left
                end = mid;
            }
        }
//        System.out.println(start);
//        System.out.println(arr[start]);

    }
}
