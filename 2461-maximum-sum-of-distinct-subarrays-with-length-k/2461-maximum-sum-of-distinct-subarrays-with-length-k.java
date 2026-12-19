class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
     long s=0;
     int n=nums.length;
     if(nums==null || k<=0 || k>nums.length)
     {
       return 0;
     }
     long max=0;
     //HashMap<Integer,Integer> mp=new HashMap<>();
     int l=0;
     HashSet<Integer> h=new HashSet<>();
     for(int r=0;r<nums.length;r++)
     { 
        /*mp.put(nums[r],mp.getOrDefault(nums[r],0)+1);

       // s=s+nums[r];
      
        if(r-l+1==k)
           {
        
            if(mp.size()==k)
            {

            max=Math.max(max,s);
            }
            s=s-nums[l];
           mp.put(nums[l],mp.getOrDefault(nums[l],0)-1);
            if(mp.get(nums[l])==0)
            {
                mp.remove(nums[l]);
            }
            l++;
            */
            //
            while(h.contains(nums[r]) || r-l+1>k)
            {
               h.remove(nums[l]);
               s=s-nums[l];
               l++;

            }
            h.add(nums[r]);
            s=s+nums[r];
            if(r-l+1==k)
            {
                max=Math.max(max,s);
            }

        }

     return max;
    }
}