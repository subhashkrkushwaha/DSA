package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


//All possible arrangement
public class Permutations { //tc = O( n! * N) sc = O(N! +N)
    public static void allPermu(ArrayList<Integer> arr,int inde, ArrayList<ArrayList<Integer>> allp){
        if(inde == arr.size()){
            allp.add(new ArrayList(arr));
            return;
        }
        for(int i=inde;i<arr.size();i++){
           Collections.swap(arr,inde,i);
            allPermu(arr,inde+1,allp);
            Collections.swap(arr,inde,i);
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<ArrayList<Integer>> allp = new ArrayList<>();
        int i=0;
             allPermu(arr,i,allp);
        System.out.println(allp);

    }
}
