class Solution {
    public int maxProfit(int[] prices) {

        if (prices.length == 1) {
            return 0;
        }

        int maxProfit = 0;
        int bestBuy = prices[0];
        int sell = 1;

        while (sell < prices.length) {

            if (prices[sell] <= bestBuy) {
                bestBuy = prices[sell];
            } else {
                if (maxProfit < prices[sell] - bestBuy) {
                    maxProfit = prices[sell] - bestBuy;
                }
            }
            sell++;
        }
        return maxProfit;
    }
}