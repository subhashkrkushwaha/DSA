package Array.Easy;

public class MoveZerosEnd {
    public static void main(String[] args) {
        int arr[]={1,0,4,0,5,6,0,5,7,9};
        int index=0,i=0;

        for(i=0;i<arr.length;i++){
            if(arr[i] != 0){
                    arr[index]=arr[i];
                    index++;
            }
        }
        while (index < arr.length){
            arr[index]=0;
            index++;
        }
        for ( i=0;i<index;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
