package practis;

public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int pro=0;
        int mi=prices[0];
        for(int i=0;i<prices.length-1;i++){
            mi = Math.min(mi,prices[i]);
            if(prices[i+1] > prices[i]){
                pro=Math.max(pro,(prices[i+1] - mi));
            }
        }
        return pro;
    }
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
}
