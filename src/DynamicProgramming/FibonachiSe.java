package DynamicProgramming;

public class FibonachiSe {

    // DP using Memoization (Top-Down)
    static int[] dp;
    public static int fibDp(int n){
        if(n <= 1){
            return n;
        }
          if(dp[n]!=0){
              return dp[n];
          }
        return dp[n] = fibDp(n-1) + fibDp(n-2);
//Method 3: DP using Tabulation (Bottom-Up)
          /*  public static int fib(int n) {
        if (n <= 1) {
            return n;
        }

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }
*/
//Space-optimized DP
/*
        int prev2 = 0;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;

            prev2 = prev1;
            prev1 = curr;
        }*/
    }

    public static void main(String[] args){
          int n=6;
        dp = new int[n + 1];
//        Arrays.fill(dp, -1);
          System.out.print(fibDp(n));
    }
}
