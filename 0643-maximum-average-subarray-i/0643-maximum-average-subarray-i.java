class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        if(k<=0 || k>n)
        {
            return 0;
        }
        int l=0,r=0;
        long s=0,max=Long.MIN_VALUE;
        
        for(r=0;r<n;r++)
        {
            s=s+nums[r];
            if(r-l+1==k)
            {
                
                max=Math.max(max,s);
                s=s-nums[l];
                l++;
            }
        }
        return (double)max/k;
    
    }
}