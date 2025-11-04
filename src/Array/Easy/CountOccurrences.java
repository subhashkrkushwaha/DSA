package Array.Easy;

import java.util.Scanner;

public class CountOccurrences{

public static void main(String args[]){
    int arr[]={2,4,5,5,5,6,6,6,1,1,1,1,7,7,9,2};
    System.out.println("Enter a Occurrences number ");
    Scanner s= new Scanner(System.in);
    int n=s.nextInt();
    int c=0;
    for(int i=0;i<arr.length;i++){
        if(n == arr[i]){
            c++;
        }
    }
    System.out.print(c);
  }
}
