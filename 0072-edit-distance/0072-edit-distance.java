class Solution {
    public int minDistance(String d1, String d2) {
        int n=d1.length();
        int m=d2.length();
        int dp[][]=new int[n+1][m+1];
        
         for(int j=0;j<=m;j++)
         {
            dp[n][j]=m-j;
           
         }
         for(int j=0;j<=n;j++)
         {
            dp[j][m]=n-j;
           
         }
         
         for(int i=n-1;i>=0;i--)
         {
            for(int j=m-1;j>=0;j--)
            {
               if(d1.charAt(i)==d2.charAt(j))
               {
                  dp[i][j]=dp[i+1][j+1];
               } 
               else
               {

               
               dp[i][j]=1+Math.min(dp[i+1][j],Math.min(dp[i+1][j+1],dp[i][j+1]));
               }

            }
         }
         return dp[0][0];

    }
}