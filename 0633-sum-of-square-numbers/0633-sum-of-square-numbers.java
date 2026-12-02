class Solution {
    public boolean judgeSquareSum(int c) {
        long l=0,r=(long)Math.sqrt(c);
        if(c==0)
        {
            return true;
        }
        while(l<=r)
        {
           
           long s=l*l+r*r;
           if(s==c)
           {
            return true;
           } 
           else if(s<c)
           {
            l++;
           }
           else

           {
            r--;
           }
        }
        return false;
    }
}