class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        List<Integer> ans=new ArrayList<>();
        
         
         int vi[]=new int[n];
         for(List<Integer> e:edges)
         {
            
            vi[e.get(1)]++;
         }
         for(int i=0;i<n;i++)
         {
            if(vi[i]==0)
            {
                ans.add(i);
            }
         }
         return ans;
        
    }
}