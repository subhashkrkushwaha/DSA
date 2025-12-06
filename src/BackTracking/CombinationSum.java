package BackTracking;

import java.util.*;

public class CombinationSum {

    public static void comSum( ArrayList<Integer> arr,int index,int target, ArrayList<Integer> com, ArrayList<ArrayList<Integer>> ans){

        if(index == arr.size() || target < 0 ){
            return;
        }
        if(target == 0){ // possible answer
             if(!ans.contains(com)){
                 ans.add(new ArrayList<>(com));
                 return;
             }
        }
        com.add(arr.get(index));
        comSum(arr,index+1,target - arr.get(index),com,ans);//single
        comSum(arr,index,target - arr.get(index),com,ans);//multiple
        com.remove(com.size()-1);
        comSum(arr,index+1,target,com,ans);//exclude

    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2,3,5));
        ArrayList<Integer> com = new ArrayList<>();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        int target =8;
        comSum(arr,0,target,com,ans);
        System.out.println(ans);
    }
}
