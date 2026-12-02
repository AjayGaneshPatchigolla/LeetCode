class Solution {
    static class DisjointSet
    {
        int n,parent[],size[];
        public DisjointSet(int n)
        {
            this.n=n;
            this.parent=new int[n];
            this.size=new int[n];
            for(int i=0;i<n;i++)
            {
                parent[i]=i;
                size[i]=1;
            }
        }

        public int findParent(int n)
        {
            if(n==parent[n])
            return n;
            return parent[n]=findParent(parent[n]);
        }

        public void union(int u,int v)
        {
            int upu=findParent(u);
            int upv=findParent(v);
            if(upu==upv)
            return;
            if(size[upu]>=size[upv])
            {
                size[upu]+=size[upv];
                parent[upv]=upu;
            }
            else
            {
                size[upv]+=size[upu];
                parent[upu]=upv;
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        DisjointSet ds=new DisjointSet(n);
        for(List<Integer> i: pairs)
        {
            ds.union(i.get(0),i.get(1));
        }
        HashMap<Integer,ArrayList<Character>> hm=new HashMap<>();
        HashMap<Integer,Integer> ci=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int parent=ds.findParent(i);
            if(!hm.containsKey(parent))
            hm.put(parent,new ArrayList<>());
            hm.get(parent).add(s.charAt(i));
        }
        for(int i: hm.keySet()){
        ci.put(i,0);
        Collections.sort(hm.get(i));
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            int parent=ds.findParent(i);
            ans.append(hm.get(parent).get(ci.get(parent)));
            ci.put(parent,ci.get(parent)+1);
        }
        return ans.toString();
    }
}