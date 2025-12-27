package Array.Easy;
// arr[]={3,4,56,7,8,38}; ans = 38;
 public class largestElement {
    public static void main(String[] args) {
        int[] arr={2,6,3,54,543,5,4,3,33,34,54,75};
//        int min=arr[0],max = arr[0];
        //First largest and smallest
/*        for(int i=0;i<arr.length;i++){
            min = Math.min(arr[i],min);
            max = Math.max(arr[i],max);
        }
        System.out.println("First Minmum and Mixumum "+min +" "+ max);*/
        //Second largest and smallest
        int  fmax = Integer.MIN_VALUE ,smax = Integer.MIN_VALUE,
             fmin = Integer.MAX_VALUE ,smin = Integer.MAX_VALUE;
//             tlmin = Integer.MAX_VALUE ,tsmin = Integer.MAX_VALUE,
//             flmin = Integer.MAX_VALUE ,fsmin = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
//         MAXIMUM
            if( arr[i] > fmax ){
                smax=fmax;  // old max becomes second max
                fmax = arr[i];
            }else if ( arr[i] != fmax &&  arr[i] > smax ){
                smax=arr[i];
            }
//           MINIMUM
            if( arr[i] < fmin){
                smin=fmin;
                fmin=arr[i];
            } else if( ( arr[i] < smin ) && arr[i] != fmin ) {
                smin=arr[i];
            }
        }
        if (smin == Integer.MAX_VALUE || smax == Integer.MIN_VALUE) {
            System.out.println("Array doesn't have enough distinct elements");
        }else {
            System.out.println("Second Minimum and Maximum " + smin + " " + smax);
        }
    }
}
