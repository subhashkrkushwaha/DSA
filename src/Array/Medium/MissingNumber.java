package Array.Medium;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr={ 1,2,3,4,6,7,8}; //out put 3
        int j=arr[0];
/*        for(int i=0;i<arr.length;i++){
            if(arr[i] != j++){
                System.out.println(j-1);
                return;
            }
        }*/
        //This only sorted Array
        int  n = arr.length +1;// missing because one element is messing so Add 1
        int totalSum = n*(n+1)/2; // Mathematical formula it is uer for n th sum calculation
        int sum =0;
        for(int val:arr){
            sum +=val;
        }
        int missing = totalSum - sum;
        System.out.println("Missing number is " + missing);
    }
}
