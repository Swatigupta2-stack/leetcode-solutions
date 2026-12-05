class Solution {
    public int maxProfit(int[] prices) {
       int maxp = Integer.MIN_VALUE;
       int minp = Integer.MAX_VALUE;
       int profit =0;
       for(int i =0; i<prices.length; i++){
         minp = Math.min(minp, prices[i]);
         profit = prices[i]-minp;
         maxp = Math.max(maxp, profit);
                
             
         }
         
       
       return maxp;
    }
}