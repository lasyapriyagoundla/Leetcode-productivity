class Solution {
    public long count(int nums[],int target){
               int n=nums.length;
        
            int l=0,r=n-1;
            long c=0;
            while(l<r)
            {
                int s=nums[l]+nums[r];
                if(s<=target)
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
      
         
    
    public long countFairPairs(int[] nums, int lower, int upper) {

        Arrays.sort(nums);
      long c=count(nums,upper)-count(nums,lower-1);
      return c;

    }
    }
        
