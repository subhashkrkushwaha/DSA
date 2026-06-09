package practis;

import java.util.Arrays;
import java.util.Scanner;

class Pair{
    String key;
    int value;
    Pair(String key, int value){
        this.key = key;
        this.value = value;
    }
}

public class AsendingOrder {

    public static void main(String[] args) {
        System.out.println("Enter the number of elements in the array");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if (n>1000){
            System.out.println("The array is too high");
            return;
        }else {
       Pair[] arr=new Pair[n];
            System.out.println("Enter key and value pairs : ");
            for(int i=0;i<n;i++){
                String key=input.next();
                int value = input.nextInt();
                arr[i] =new Pair(key,value);
            }
            //sorting Logic and out put
            Arrays.sort(arr,(a,b)->{
                if(a.value != b.value){
//                    return a.value-b.value;//sort by value
                    return Integer.compare(a.value,b.value);
                }else {
                    return a.key.compareTo(b.key);//sort by if value is same
                }
            });
             // out put
            System.out.println("Sorted result : ");
            for (Pair pair :arr){
                System.out.println(pair.key+" "+pair.value);
            }
        }
    }
}
