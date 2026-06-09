package Array.Medium;

import java.util.HashSet;
import java.util.Set;

//Time/space complexity O(n + m)
public class IntersectionUnionTwoArrays {

    public static void main(String args[]){
        int[] arr1 = {1, 2, 3, 4}, arr2 = {3, 4, 5, 6};    //→ Intersection: [3, 4], Union: [1, 2, 3, 4, 5, 6]
        int[] union  = new int[arr1.length+arr2.length];
        int[] intersection=new int[arr1.length+arr2.length];

        Set<Integer> s  = new HashSet<>();
                                                  //union
        System.out.print ("Union  ");
        for(int i=0;i<arr1.length;i++){
            s.add(arr1[i]);
        }
        for (int j=0;j<arr2.length;j++){
            s.add(arr2[j]);
        }
        System.out.println(s);
                                                //interSection
        System.out.print("\nInter Section ");
        Set<Integer> a1= new HashSet<>();
        for(int val:arr1){
            a1.add(val);
        }
        Set<Integer> interSection = new HashSet<>();
        for (int j=0;j<arr2.length;j++){
           if(a1.contains(arr2[j])){
            interSection.add(arr2[j]);
           }
        }
        System.out.println(interSection);
    }
}
