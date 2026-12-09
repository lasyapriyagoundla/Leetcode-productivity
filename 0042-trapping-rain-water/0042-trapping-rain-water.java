class Solution {
    public int trap(int[] height) {
     int l=0,r=height.length-1;
     int leftm=height[l];
     int rightmx=height[r];
     int w=0;
     while(l<r)
     {
        if(leftm<rightmx)
        {
            l++;
            leftm=Math.max(leftm,height[l]);
            w=w+leftm-height[l];
        }
        else
        {
            r--;
           rightmx=Math.max(rightmx,height[r]);
            w=w+rightmx-height[r];
        }
     }
    return w;

    }
}