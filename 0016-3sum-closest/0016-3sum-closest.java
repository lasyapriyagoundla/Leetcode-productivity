class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int bs=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length;i++)
        {
            int l=i+1,r=nums.length-1;
            while(l<r)
            {
                int s=nums[i]+nums[l]+nums[r];
               if(Math.abs(s-target)<Math.abs(bs-target))
               {
                bs=s;
               }
               if(s==target)
               {
                return s;

               }
               else if(s<target)
               {
                l++;
               }
               else
               {
                r--;
               }

            }
        }
            return bs;
    }
}