package Array.Hard;

import java.util.HashMap;
import java.util.Scanner;

/*
  ⏱ O(N) using HashMap
 📦 O(N)*/
public class SubarraysWithSum {
    public static void main(String[] args) {
//        int arr[]={3,4,7,2,-3,1,4,2};
        int arr[]={1,2,3};
//        int arr[]={1,1,1};
//        int arr[]={0,0,0};
        int count=0,prifixedSum=0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a k value");
        int k = scanner.nextInt();
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        for(int i=0;i< arr.length;i++){
            prifixedSum+=arr[i];
            hashMap.put(i,prifixedSum);
        }



        System.out.println(hashMap);
        //using brute force
/*        for (int i = 0;i<arr.length;i++){
            sum=0;
           for(int j=i;j<arr.length;j++){
               sum +=arr[j];
               if(sum == k){
                   ++count;
               }
           }
        }*/


        System.out.println("The sum of k value "+ count);
    }
}
