class Solution {
    static class Pair
    {
        int x,y;
        Pair(int x,int y)
        {
            this.x=x;
            this.y=y;
        }
    }
    static int dx[]={-1,0,1,0};
    static int dy[]={0,1,0,-1};
    public void dfs(int i,int j,int heights[][],int vis[][],boolean ocean[][],int r,int c)
    {
        vis[i][j]=1;
        ocean[i][j]=true;
        for(int k=0;k<4;k++)
        {
            int ni=dx[k]+i;
            int nj=dy[k]+j;
            if(ni>=0 && ni<r && nj>=0 && nj<c && vis[ni][nj]==0 && heights[ni][nj]>=heights[i][j])
            dfs(ni,nj,heights,vis,ocean,r,c);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int r=heights.length,c=heights[0].length;
        List<List<Integer>> ans=new ArrayList<>();
        boolean isPacific[][]=new boolean[r][c];
        boolean isAtlantic[][]=new boolean[r][c];
        int vis[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            dfs(i,0,heights,vis,isPacific,r,c);
        }
        for(int i=0;i<c;i++)
        {
            dfs(0,i,heights,vis,isPacific,r,c);
        }
        vis=new int[r][c];
        for(int i=0;i<r;i++)
        {
            dfs(i,c-1,heights,vis,isAtlantic,r,c);
        }
        for(int i=0;i<c;i++)
        {
            dfs(r-1,i,heights,vis,isAtlantic,r,c);
        }

        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(isPacific[i][j] && isAtlantic[i][j])
                {
                    List<Integer> tmp=new ArrayList<>();
                    tmp.add(i);
                    tmp.add(j);
                    ans.add(tmp);
                }
            }
        }
        return ans;
    }
}