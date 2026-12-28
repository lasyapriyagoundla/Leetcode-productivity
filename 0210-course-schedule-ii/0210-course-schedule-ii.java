class Solution {
    public int[] findOrder(int nv, int[][] pre) {

        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < nv; i++) {
            g.put(i, new ArrayList<>());

        }
        int in[] = new int[nv];
        for (int e[] : pre) {
            int u = e[1];
            int v = e[0];
            g.get(u).add(v);
            in[v]++;
        }
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> vis = new HashSet<>();
        int ans[] = new int[nv];
        for (int i = 0; i < nv; i++) {
            if (in[i] == 0) {
                
                q.add(i);
                vis.add(i);
            }

        }
        int c = 0;
        while (!q.isEmpty()) {
            int u = q.remove();
            ans[c++]=u;
            for (int v : g.get(u)) {
                if (!vis.contains(v)) {
                    in[v]--;
                    if (in[v] == 0) {

                        q.add(v);
                        vis.add(v);
                        
                    }
                }
            }
        }
        if(c!=nv)
        {
            return new int[0];
        }
      
        return ans;


    }
}