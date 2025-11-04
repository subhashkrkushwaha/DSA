package Recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class SubSet {
    public static void allSubset(ArrayList<Integer>  arr,ArrayList<Integer>  ans ,int i){
        if(i== arr.size()){
            System.out.print("[ ");
            for(int val: ans){
                System.out.print(val+" ");
            }
            System.out.print("]\n");
            return;
        }
        //include
        ans.add(arr.get(i));
        allSubset(arr,ans,i+1);
       //exclude            // backtracking
        ans.removeLast();
        allSubset(arr,ans,i+1);

    }
    public static void main(String[] args) {
        int i=0;
        ArrayList<Integer> arr =new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> ans =new ArrayList<>();
        allSubset(arr,ans,i);
    }
}
