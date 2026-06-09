package practis;


//not solve
public class BestTimeToBuyAndSellStockIV {
    public static int maxProfit(int k, int[] prices) {
        int maxi=0;
        int currentm=0;
        for(int j=1; j<k; j++){
            for(int i=0;i<prices.length-1;i++){
                currentm=prices[i+1]-prices[i];
                if(prices[i+1] > prices[i])
                    maxi+=prices[i+1]-prices[i];
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
         int k = 2;
         int[] prices = {3,3,5,0,0,3,1,4};
         System.out.println(maxProfit(k, prices));
    }
}
