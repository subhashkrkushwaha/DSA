package DynamicProgramming;

public class ClimbingStairs {

    static int dp[];
      public static int climbingStair(int n) {
          if (n == 1 || n ==2) {return n;}

          //tabulation
          int previous1=2; // n-1
          int previous2=1; // n-2
          int result = previous2;
//          dp[1]=1;
//          dp[2]=2;

          for(int i=3;i<=n;i++){
              //Already calculate value
//              dp[i] = dp[i-1] + dp[i-2];
              result = previous2 + previous1;
              previous1=previous1;
              previous2=result;

          }
          return result;
//          return  dp[n] ;
         // memonization
//          //Already calculate value
//             if(dp[n] != 0){
//                 return dp[n];
//             }
//           dp[n] = climbingStair(n-1) + climbingStair( n-2);
//          return  dp[n] ;

      }
    public static void main(String[] args){
          int n=3;
                    dp =new int[n+1];
           System.out.print(climbingStair(n));
    }
}
