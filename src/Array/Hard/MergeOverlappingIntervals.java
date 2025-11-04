package Array.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

//Given a collection of intervals, merge all overlapping intervals and return an array of the non-overlapping intervals.
// time O(n log n) space (n)
public class MergeOverlappingIntervals {
    public static int [][] margeInterVal(int[][] intervals){
        if(intervals.length <= 1){
            return intervals;
        }
        Arrays.sort(intervals,Comparator.comparing(a-> a[0]));
        ArrayList<int[]> list= new ArrayList<>();
      int[] newInterval= intervals[0];
      list.add(newInterval);

      for(int[] interval : intervals){
           if(interval[0]<= newInterval[1]){
               //OverLapping interval
               //update the end if needed
               newInterval[1] = Math.max(newInterval[1],interval[1]);
           }else {
             // Disjoint interval
             // add new interval to the list
               newInterval = interval;
               list.add(newInterval);
           }
      }

        return  list.toArray(new  int[list.size()][]);
    }
    public static void main(String[] args) {
        int[][] arr= {{1,3},{2,6},{8,10},{15,18}};// → Output: [[1,6],[8,10],[15,18]]
        margeInterVal(arr);

       for (int[] val : arr){
           System.out.print(Arrays.toString(val)+" ");
       }

    }
}
