package practis;

public class BestTimeToBuyAndSellStockII {
    public static int maxProfit(int[] prices) {
        int totalP=0;
        for(int i=0;i<prices.length-1;i++){
            if(prices[i+1] > prices[i]){
                totalP +=prices[i+1]-prices[i];
            }
        }
        return totalP;
    }
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
}
