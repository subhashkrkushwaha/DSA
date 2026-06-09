package Array.Hard;
import java.util.HashMap;
//Find All Subarrays With Sum = K
public class SubarraysSumK {
    public static int allSubarraysSumK(int[] arr, int k) {
        int sum=0,count=0;
        HashMap<Integer,Integer> map= new HashMap<>();
        //base case
        map.put(0,1);

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(map.containsKey(sum-k)){
            count+=map.get(sum-k);
            }
            // store current prefix sum
            map.put(sum,map.getOrDefault(sum,0)+1);
        }

        //using brute force
/*        for(int i=0;i<arr.length;i++){
            sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[j];
              if(sum == k){
                  count++;
              }
            }
        }*/
        return count;
    }
    public static void main(String[] arg){
        int[] arr={2,2,2};
        int k=4;
        System.out.println(allSubarraysSumK(arr,k));
    }
}
