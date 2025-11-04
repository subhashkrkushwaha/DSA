package Array.Medium;


//An element is called a leader if it is greater than all elements to its right side. Find all such leaders in the array.
//Input: [16, 17, 4, 3, 5, 2] → Output: [17, 5, 2]  and time O(n) and space O(1)
public class LeadersArray {
    public static void main(String[] args) {
        int[] arr={16, 17, 4, 3, 5, 2};
        int n=arr.length;
        int leaderRight=arr[arr.length-1];
        System.out.print(leaderRight+" ");

        for(int i=n-2;i>=0;i--){
            if(arr[i] > leaderRight){
                leaderRight=arr[i];
                System.out.print(arr[i]+ " ");
            }
        }
    }
}
