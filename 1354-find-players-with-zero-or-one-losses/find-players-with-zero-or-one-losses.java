class Solution {
    static class Pair
    {
        int m,w;
        Pair(int m,int w)
        {
            this.m=m;
            this.w=w;
        }
    }
    public List<List<Integer>> findWinners(int[][] matches) {
        Pair players[]=new Pair[100001];
        for(int i=1;i<100001;i++)
        players[i]=new Pair(0,0);
        for(int i[]: matches)
        {
            players[i[0]].m+=1;
            players[i[1]].m+=1;
            players[i[0]].w+=1;
        }
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<2;i++)
        ans.add(new ArrayList<>());
        for(int i=1;i<100001;i++)
        {
            int m=players[i].m,w=players[i].w;
            if(m==w && (m!=0))
            ans.get(0).add(i);
            else if(m-w==1)
            ans.get(1).add(i);
        }
        return ans;
    }
}