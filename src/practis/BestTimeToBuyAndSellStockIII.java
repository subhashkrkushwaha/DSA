package practis;

public class BestTimeToBuyAndSellStockIII {
    public static int maxProfit(int[] prices) {
        int firstb=Integer.MAX_VALUE,firsts=0,secondb=Integer.MAX_VALUE,seconds=0;
        for (int i = 0; i < prices.length; i++) {
            //first buy
            firstb=Math.min(firstb,prices[i]);
            //first sell
            firsts=Math.max(firsts,prices[i]-firstb);
            //second buy
            secondb=Math.min(secondb,prices[i]-firsts);
            //second sell
            seconds=Math.max(seconds,prices[i]-secondb);
        }
        return seconds;
    }
    public static void main(String[] args) {
      int[] princes= {1,2,4,2,5,7,2,4,9,0};//expected 13
        System.out.println(maxProfit(princes));
    }
}
