package Array.Easy;
// Given an array of integers, calculate the sum and the average of all the elements.
// Input: [1, 2, 3, 4, 5] → Output: Sum = 15, Average = 3.0
public class SumAverage {
    public static void main(String[] args) {
       int arr[]={1,2,3,4,5},sum=0, average=0;
       for (int i=0;i<arr.length;i++){
           sum +=arr[i];
           average++;
       }
       average = sum/average;
        System.out.println("sum "+sum + " Average "+average);
    }
}
