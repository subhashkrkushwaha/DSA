package Array;

public class SingleElementInAr {
    public static void main(String[] args) {

        int[] arr = {1,1,2,2,3,3,4,4,5,5,6,6,7,7,8};

        int n = arr.length;
        int start = 0;
        int end = n - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            // make mid even
            if (mid % 2 == 1) {
                mid--;
            }

            if (arr[mid] == arr[mid + 1]) {
                start = mid + 2;
            } else {
                end = mid;
            }
        }

        System.out.println("index " + start);
        System.out.println("value " + arr[start]);
    }
}
