package com.array.leetcode;
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/
public class BuyAndSellV1 {
    public static void main(String[] args) {
        int[] prices={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(maxProfit(prices));
    }
    private static int maxProfit(int[] prices) {
        int maxProfit=0;
        int minPrice=Integer.MAX_VALUE;

        for(int price:prices){
            if(price<minPrice)
                minPrice=price;

            int profit= price-minPrice;
            if(profit>maxProfit)
                maxProfit=profit;
        }
        return maxProfit;
    }
}
