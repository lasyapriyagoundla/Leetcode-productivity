class Solution {
    public int maxProfit(int[] prices) {
       int n=prices.length;
       int l=0;
       int r=l+1;
       int p=0,max=0;
       while(r<n)
       {
         if(prices[r]>prices[l])
         {
            p=prices[r]-prices[l];
            max=Math.max(max,p);
            r++;
         }  
         else
         {
            l=r;
            r++;
         }
       }
       return max; 
    }
}