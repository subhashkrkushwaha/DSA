package Array.Easy;

public class ReverseArray {
    public static void main(String[] args) {
        int arr[] = {2, 3, 45, 53, 5, 2, 6, 9, 8};
        int n = arr.length;
        int ans[] = new int[n];

       for(int i=n-1,j=0;i>=0;i--,j++){
           ans[j]=arr[i];
       }
       for (int val : ans){
           System.out.print(val+" ");
       }
    }


}
