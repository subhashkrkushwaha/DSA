package Array.Medium;
//Rearrange Array Alternately (Max, Min, Max, Min …)
// Time O(n) and space O(1) Input: [1, 2, 3, 4, 5, 6, 7] → Output: [7, 1, 6, 2, 5, 3, 4]
public class RearrangeAlternately {

    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6,7};//Given a sorted array,
        int n = arr.length;
        int maxIdx = n - 1;//Current largest element right side
        int minIdx = 0; // Current smallest element left side
        int maxElem = arr[n - 1] + 1; // number greater than all elements
        // Encode both values into one position
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                // even index → place maximum element
                arr[i] = arr[i] + (arr[maxIdx] % maxElem) * maxElem;
                maxIdx--;
            } else {
                // odd index → place minimum element
                arr[i] = arr[i] + (arr[minIdx] % maxElem) * maxElem;
                minIdx++;
            }
        }
        // Decode actual rearranged values
        for (int i = 0; i < n; i++) {
            arr[i] = arr[i] / maxElem;
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
