class Solution {
    public int maxScore(int[] c, int k) {
        int n=c.length;
        int s=0,max=Integer.MAX_VALUE,l=0,ts=0;
        for(int x:c)
        {
            ts=ts+x;

        }
        if(k==n)
        {
            return ts;
        }

       for(int r=0;r<n;r++)
       {
        s=s+c[r];
        if(r-l+1==n-k)
        {
            max=Math.min(max,s);
            s=s-c[l];
            l++;

        }
       } 
       return ts-max;
    }
}