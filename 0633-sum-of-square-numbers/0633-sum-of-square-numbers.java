class Solution {
    public boolean judgeSquareSum(int c) {
        long l=0,r=(long)Math.sqrt(c);
        if(c==0)
        {
            return true;
        }
        while(l<=r)
        {
           long a=l;
           long b=r;
           long s=a*a+b*b;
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