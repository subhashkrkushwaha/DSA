package practis;

public class MaximumPointsYouCanObtainFromCards1423 {

    public static int maxScore(int[] cardPoints, int k) {
     int mix=0,sum=0;
         int lsum=0,rsum=0;
         for(int left=0;left<k;left++){ //left
             lsum+=cardPoints[left];
         }
        mix=Math.max(mix,lsum+rsum);
         int righte =cardPoints.length-1;
         for(int i=k-1;i>=0;i--){ //right
             lsum=lsum - cardPoints[i];
             rsum=rsum + cardPoints[righte];
             righte = righte-1;
             mix=Math.max(mix,lsum+rsum);
         }

        return mix;
    }
    static void main(String[] args) {
        int[] cardPoints = {1,2,3,4,5,6,1};
        int k = 3;
        System.out.println(maxScore(cardPoints, k));
    }
}
