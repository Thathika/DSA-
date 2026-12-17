class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0];
        int max=0;
        for(int i=0;i<prices.length;i++){
            
            if(prices[i]<mini){
                mini=prices[i];
            }
            int t=prices[i]-mini;
            if(t>max){
                max=t;
            }
        }
        return max;
        
    }
}