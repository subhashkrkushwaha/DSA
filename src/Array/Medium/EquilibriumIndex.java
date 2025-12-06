package Array.Medium;

//Find Equilibrium Index (Prefix Sum = Suffix Sum)
//An index i is called an equilibrium index if the sum of elements before i is equal to the sum of elements after i.
//Input: [1, 3, 5, 2, 2] → Output: 2 (because 1 + 3 = 2 + 2)     time O(n) and space O(1)
public class EquilibriumIndex {
    public static void main(String[] args) {
        int[] arr=  {10, -10, 5, 2, 3, 0};//Output: 2 (because 1 + 3 = 2 + 2)
         int leftS=0,rightS=0,totalS=0;//,n=arr.length-1;
        for (int val : arr) {
            totalS += val;                           // Step 1: total sum
        }

        for (int i = 0; i < arr.length; i++) {
             rightS = totalS - leftS - arr[i];       // Step 2: calculate right sum
            if (leftS == rightS  && leftS != 0 ) {
                System.out.println("Equilibrium index = " + i + " (Sum = " + leftS + ")");
                return;
            }
            leftS += arr[i];                         // Step 3: update left sum
        }

        System.out.println("No equilibrium index found");

/*         for(int i=0;i<arr.length;i++){
             leftS +=arr[i];
             rightS += arr[n--];
             if(leftS == rightS){
                 System.out.print("equilibrium index "+ ++i + " sum = "+leftS );
                 return;
             }
         }*/
    }
}
