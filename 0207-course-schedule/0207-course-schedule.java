class Solution {
    public boolean canFinish(int nv, int[][] pre) {
       
       Map<Integer,List<Integer>> g=new HashMap<>();
       for(int i=0;i<nv;i++)
       {
          g.put(i,new ArrayList<>());
       }
       int []in=new int[nv];
       for(int[] e:pre)
       {

          int u=e[1];//from u there is an edge to v
          int v=e[0];
          //store it
          g.get(u).add(v);
          // u to v there is an edge we need to increase the v
         in[v]++;
         //start the bfs
       }
       Queue<Integer> q=new LinkedList<>();
       Set<Integer> vist=new HashSet();
       //all the vertices whose degrree is 0 add that into the queue
       //and keep marking visited
       //when something is 0 we need to mark so use for loop instead of for each loop
       for(int i=0;i<nv;i++)
       {
        if(in[i]==0)
        {
        q.add(i);
        vist.add(i);

        }

       }
       int c=0;
       while(!q.isEmpty())
       {
          int u=q.remove();
          c++;
          for(int v:g.get(u))
          {
            if(!vist.contains(v))
            {
                in[v]--;
                if(in[v]==0)
                {
                    q.add(v);
                    vist.add(v);
                }
            }
          }

       }
       return c==nv;


    }
}