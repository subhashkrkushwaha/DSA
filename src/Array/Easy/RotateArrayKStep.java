package Array.Easy;
/*Given an array, rotate the elements by k positions to the left or right.

Example:
Input: [1, 2, 3, 4, 5, 6, 7], k = 3
Right Rotation → [5, 6, 7, 1, 2, 3, 4]
Left Rotation → [4, 5, 6, 7, 1, 2, 3]*/
public class RotateArrayKStep {

    static  void revers(int arr[],int start , int end){
        while (start<end){
            int tamp=arr[start];
            arr[start]=arr[end];
            arr[end]=tamp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int[] arr ={1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        // Normalize k if it's larger than array length
        k = k % arr.length;
        //Right Rotation
        revers(arr,0,arr.length-1);
        revers(arr,0,k-1);
        revers(arr,k,arr.length-1);
        System.out.println("Right Rotation ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("Left Rotation");
        int[] arr2 ={1, 2, 3, 4, 5, 6, 7};
        k = k % arr2.length;
        // Left Rotation
        revers(arr2,0,k-1);             // Step 1: Reverse first k elements
        revers(arr2,k , arr2.length-1);      // Step 2: Reverse the rest
        revers(arr2,0,arr2.length-1);   // Step 3: Reverse entire array
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }

    }
}
