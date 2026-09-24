package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSet {
    //Print All subSet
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

    // Return All Subset
    public static void getAllSubSet(ArrayList<Integer> arr,ArrayList<Integer> ans,int i, ArrayList<ArrayList<Integer>> all){
        if(i == arr.size()){
            all.add(new ArrayList<>(ans));
            return;
        }
        // include
        ans.add(arr.get(i));
        getAllSubSet(arr,ans,i+1,all);

        ans.remove(ans.size() - 1);
        //exclude
        getAllSubSet(arr,ans,i+1,all);
    }

    // print All subSet but here can be duplicate value time complexity 0(2^n  * n)
    public static void duplicateAllSubSte(ArrayList<Integer>  arr,ArrayList<Integer>  ans ,int i,ArrayList<ArrayList<Integer>> all){
        if(i== arr.size()){
            all.add(new ArrayList<>(ans));
            return;
        }
        //include
        ans.add(arr.get(i));
        duplicateAllSubSte(arr,ans,i+1,all);

        ans.remove(ans.size()-1);
        //exclude and skip duplicate
        int index = i +1;
        while (index < arr.size() && arr.get(index) == arr.get(index -1 )){
            index++;
        }
        duplicateAllSubSte(arr,ans,index,all);

    }
    public static void main(String[] args) {
        //all subset 1
        int i=0;
//        ArrayList<Integer> arr =new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> ans =new ArrayList<>();
//        allSubset(arr,ans,i);


        // all subset but here and duplicate value like 1,2,2        2
        ArrayList<Integer> arr =new ArrayList<>(Arrays.asList(1,2,2));
        ArrayList<ArrayList<Integer>> all = new ArrayList<>();
         duplicateAllSubSte(arr,ans,i,all);
        System.out.println(all);


// Get All subset             3

//              ArrayList<ArrayList<Integer>> all = new ArrayList<>();
//         getAllSubSet(arr,ans,i,all);
//        System.out.println(all);

    }
}
