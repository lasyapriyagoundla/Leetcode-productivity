class Solution {
    public int countPairs(List<Integer> nums, int target) {
       Collections.sort(nums);
     int l=0,r=nums.size()-1;
     int c=0;
     while(l<r)
     {
        int s=nums.get(l)+nums.get(r);
        if(s<target)
        {
            c=c+r-l;
            l++;
        }
        else
        {
            r--;
        }
     }
 return c;
    }
}