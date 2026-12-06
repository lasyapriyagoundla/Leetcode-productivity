class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int n=nums.size();
        int c=0;
        Collections.sort(nums);
        int l=0,r=n-1;
        while(l<r)
        {

        
                if(nums.get(l)+nums.get(r)<target)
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