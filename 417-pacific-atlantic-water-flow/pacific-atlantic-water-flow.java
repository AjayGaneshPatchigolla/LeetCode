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
    static boolean isPacific,isAtlantic;
    public void dfs(int val,int i,int j,int r,int c,int vis[][],int heights[][],HashMap<String,Boolean> hm)
    {
        if(hm.containsKey(i+" "+j))
        {
            isPacific=true;
            isAtlantic=true;
            return;
        }
        vis[i][j]=1;
        if(i==0 || j==0)
        isPacific=true;
        if(i==(r-1) || j==(c-1))
        isAtlantic=true;
        if(isPacific && isAtlantic)
        return;
        for(int k=0;k<4;k++)
        {
            int nx=dx[k]+i;
            int ny=dy[k]+j;
            if(nx>=0 && nx<r && ny>=0 && ny<c && vis[nx][ny]==0 && heights[nx][ny]<=val)
            dfs(heights[nx][ny],nx,ny,r,c,vis,heights,hm);
        }
        vis[i][j]=0;
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int r=heights.length,c=heights[0].length;
        List<List<Integer>> ans=new ArrayList<>();
        HashMap<String,Boolean> hm=new HashMap<>();
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                int vis[][]=new int[r][c];
                isPacific=false;
                isAtlantic=false;
                dfs(heights[i][j],i,j,r,c,vis,heights,hm);
                if(isPacific && isAtlantic)
                {
                    List<Integer> tmp=new ArrayList<>();
                    tmp.add(i);
                    tmp.add(j);
                    ans.add(tmp);
                    hm.put(i+" "+j,true);
                }
            }
        }
        return ans;
    }
}