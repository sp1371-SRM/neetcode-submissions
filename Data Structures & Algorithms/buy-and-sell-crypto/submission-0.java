class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyPrice = 0;
        int potProfit = 0;
        int minPrice = prices[0];
        for ( int sellPrice = 1; sellPrice < prices.length ; sellPrice++){
            potProfit = prices[sellPrice]- minPrice;
            if ( potProfit > maxProfit){
                maxProfit = potProfit;
            }
            if (prices[sellPrice]<minPrice){
                minPrice = prices[sellPrice];
            }
        }
        return maxProfit;

    }
}
