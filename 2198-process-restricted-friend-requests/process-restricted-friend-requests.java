class Solution {
    static class DisjointSet
    {
        int n,parent[];
        HashMap<Integer,HashSet<Integer>> hm;
        public DisjointSet(int n,HashMap<Integer,HashSet<Integer>> hm)
        {
            this.n=n;
            this.hm=hm;
            this.parent=new int[n];
            for(int i=0;i<n;i++)
            parent[i]=i;
        }

        private int findParent(int n)
        {
            if(parent[n]==n)
            return n;
            return parent[n]=findParent(parent[n]);
        }

        private List<Integer> findGroup(int node)
        {
            List<Integer> tmp=new ArrayList<>();
            for(int i=0;i<n;i++){
                if(findParent(i)==node)
                tmp.add(i);
            }
            return tmp;
        }

        public boolean union(int u,int v)
        { 
            int upu=findParent(u);
            int upv=findParent(v);
            List<Integer> g1=findGroup(upu);
            List<Integer> g2=findGroup(upv);
            for(int i: g1)
            {
                for(int j: g2)
                {
                    if(hm.containsKey(i) && hm.get(i).contains(j))
                    return false;
                }
            }

            parent[upu]=upv;
            return true;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        HashMap<Integer,HashSet<Integer>> hm=new HashMap<>();
        for(int i[]: restrictions)
        {
            if(!hm.containsKey(i[0]))
            hm.put(i[0],new HashSet<>());
            if(!hm.containsKey(i[1]))
            hm.put(i[1],new HashSet<>());
            hm.get(i[0]).add(i[1]);
            hm.get(i[1]).add(i[0]);
        }
        boolean ans[]=new boolean[requests.length];
        int ind=0;
        DisjointSet ds=new DisjointSet(n,hm);
        for(int i[]: requests)
        {
            if(ds.union(i[0],i[1]))
            ans[ind++]=true;
            else
            ans[ind++]=false;
        }
        return ans;
    }
}