class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        List<Integer> ans=new ArrayList<>();
        
         Map<Integer,List<Integer>>g=new HashMap<>();
         for(int i=0;i<n;i++)
         {
            g.put(i,new ArrayList<>());
         }
         int vi[]=new int[n];
         for(List<Integer> e:edges)
         {
            int u=e.get(0);
            int v=e.get(1);
            g.get(u).add(v);
            vi[v]++;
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