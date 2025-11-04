package Recursion;

import java.util.Vector;

public class isSorted {

    public static boolean sorted(int[] arr,int n){
         if(n == 0 || n == 1){
             return  true;
         }
        return  (arr[n-1] >= arr[n-2]) && sorted(arr,n-1);
    }
    public static void main(String[] args) {
        int n=6;
        int arr[]={1,2,3,4,5,6,8,2};
        System.out.println( sorted(arr,arr.length));
    }
}
