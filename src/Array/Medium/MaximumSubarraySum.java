package Array.Medium;


//Input: [-2,1,-3,4,-1,2,1,-5,4] → Output: 6 (Subarray [4,-1,2,1])
public class MaximumSubarraySum {
    public static void main(String arsg[]){
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
          int start=0,end=0,sum=0,maxs=0;
//Brute force
/*          for(int i=0;i<arr.length;i++){
              sum=0;
              for(int j=i;j<arr.length;j++){
                  sum+=arr[j];
                  if(sum>maxs){
                      maxs=sum;
                      start=i;
                      end=j;
                  }
              }
          }*/
        // using kadane's Algorithm
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            maxs = Math.max(sum,maxs);
            if(sum < 0){
                    start=i+1;
                    sum=0;
                }
                if(sum < maxs){
                    end=i-1;
                }
        }
        System.out.print("[");
        for (int i= start;i<end;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("]");
        System.out.println(maxs);

        // using kadane's algo
/*        for(int i=0;i<arr.length;i++){
            sum=Math.max(arr[i],arr[i]+sum);
            maxs = Math.max(sum,maxs);
        }
        System.out.println(maxs);*/


    }
}
