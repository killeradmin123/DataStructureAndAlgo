package com.array.leetcode;
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description/
public class BuyAndSellV2 {
    public static void main(String[] args) {
        int[] prices={1,2,3,4,5};
        System.out.println(totalProfit(prices));
    }

    private static int totalProfit(int[] prices) {
        int totalProfit =0;

        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                totalProfit+=prices[i]-prices[i-1];
            }
        }
        return totalProfit;
    }
}
