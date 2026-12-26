class Solution {
    public int longestPalindromeSubseq(String s) {
        int ans=0;
        int n=s.length();
        int dp[][]=new int[n+1][n+1];
        StringBuilder sb=new StringBuilder(s);
        sb.reverse();
        String s2=sb.toString();
        for(int i=n-1;i>=0;i--)
        {
            for(int j=n-1;j>=0;j--)
            {
                if(s.charAt(i)==s2.charAt(j))
                {
                    dp[i][j]=1+dp[i+1][j+1];
                }
                else
                {
                    dp[i][j]=Math.max(dp[i][j+1],dp[i+1][j]);
                }
            }
        }
        return dp[0][0];
    }
}