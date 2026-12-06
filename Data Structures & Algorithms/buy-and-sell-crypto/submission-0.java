class Solution {
    public int maxProfit(int[] prices) {
        // min number of elements in prices?
        // return - max profit you can earn
        // do you have to sell the stock?
        // so you can only buy stocks on one day and you have to sell the stocks on a different day
        // brute force would be for loop
        int maxProfit = 0;
        for (int buy = 0; buy < prices.length - 1; buy++) {
            for (int sell = buy + 1; sell < prices.length; sell++) {
                if (prices[buy] < prices[sell]) {
                    int profit = prices[sell] - prices[buy];
                    if(profit > maxProfit) {
                        maxProfit = profit;
                    }
                }
            }
        }

        return maxProfit;
    }
}
