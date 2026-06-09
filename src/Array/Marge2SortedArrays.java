package Array;

import java.util.Arrays;

public class Marge2SortedArrays {
    public static void main(String[] args) {
        int a[] ={1,2,3,0,0,0},m=3,b[]={2,5,6,}, n=3;
        int i= m-1;// last valid index of a
        int j=n-1; // last valid index of b
        int k = m+n-1; // total index


        //marge two array
        while (i >=0 && j >=0){
            if(a[i]>= b[j]){
                a[k--]=a[i--];
            }else {
                a[k--]=b[j--];
            }
        }
        // if any elements remain in b[]
        while (j>=0){
            a[k--]=b[j--];
        }


        //Normal think solve not optimise way to solve
/*        int i=0,k=0;
        for( i=0,k=0;i<m;i++){
            if(a[i]<b[k]){
            }else if(a[i]==b[k]){
            } else {
                int temp = a[i];
                a[i] = b[k];
                b[k] = temp;
            }
        }
        i=b.length;
        for( k=0;k<n;k++){
            a[i]=b[k];
              i++;
        }*/

        System.out.println(Arrays.toString(a));
    }
}
