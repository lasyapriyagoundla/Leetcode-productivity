class Solution {
    public List<String> findAllRecipes(String[] rep, List<List<String>> ing, String[] sup) {
        
        Set<String> s=new HashSet<>();
        Set<String> r=new HashSet<>();
        for(String x:sup)
        {
            s.add(x);
        }
        for(String d:rep)
        {
            r.add(d);
        }
        Map<String,List<String>>g=new HashMap<>();
        Map<String,Integer> in=new HashMap<>();
        for(int i=0;i<rep.length;i++)
        {
            //String u=e.get(i);
            String v=rep[i];
            for(String u:ing.get(i))
            {
            if(!g.containsKey(u))
            {
                g.put(u,new ArrayList<>());

            }
            g.get(u).add(v);
            in.put(v,in.getOrDefault(v,0)+1);  
            }
        }
        Queue<String> q=new LinkedList<>();
        for(String st:sup)
        {
           
                q.add(st);
             
        }
        int c=0;
        List<String> ans=new ArrayList<>();
        while(!q.isEmpty())
        {
           String u=q.remove();
         
           for(String v:g.getOrDefault(u,Collections.emptyList()))
           {
              in.put(v,in.getOrDefault(v,0)-1);
              if(in.get(v)==0)
              {
                       q.add(v);
                       if(r.contains(v))
                       {
                        ans.add(v);
                       }
              }
           }
        }
        return ans;

    }
}