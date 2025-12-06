package Array.Medium;

//Given an array of positive integers and a target sum, find a continuous subarray that adds up to the given sum.
//Input: [1, 2, 3, 7, 5], sum = 12 → Output: [2, 3, 7]
// time O(n) and space O(1)
public class SubarrayGivenSum {

    public static void main(String[] args) {
         int[] arr={1,2,3,7,5};
         int targetSum = 12,start=0;
         int currSum=0;

         for(int end=0;end<arr.length;end++){
             currSum +=arr[end];
             // shrink window from left if sum > target
             while (currSum >targetSum  && start <= end){
                 currSum -=arr[start];
                 start++;
             }
             if(currSum == targetSum){
                 for(int j =start;j<=end;j++){
                     System.out.print(arr[j]+" " );
                 }
                 return;
             }
         }
    }
}
