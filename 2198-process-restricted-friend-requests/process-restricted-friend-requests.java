class Solution {
    static class DisjointSet
    {
        int n,parent[],restrictions[][];
        public DisjointSet(int n,int restrictions[][])
        {
            this.n=n;
            this.restrictions=restrictions;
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

        public boolean union(int u,int v)
        { 
            int upu=findParent(u);
            int upv=findParent(v);
            if(upu==upv)
            return true;
            for(int i[]: restrictions)
            {
                int rp1=findParent(i[0]);
                int rp2=findParent(i[1]);
                if((upu==rp1 && upv==rp2) || (upu==rp2 && upv==rp1))
                {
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
        DisjointSet ds=new DisjointSet(n,restrictions);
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