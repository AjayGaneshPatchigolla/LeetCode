class Solution {
    static int dx[]={-1,0,1,0};
    static int dy[]={0,1,0,-1};
    static int rec(int sx,int sy,int ex,int ey,int r,int c,int ec,int vis[][],int grid[][])
    {
        if(ec==0 && sx==ex && sy==ey)
        return 1;
        int ans=0;
        for(int k=0;k<4;k++)
        {
            int nx=dx[k]+sx;
            int ny=dy[k]+sy;
            if(nx>=0 && nx<r && ny>=0 && ny<c && (grid[nx][ny]==0 || grid[nx][ny]==2) && vis[nx][ny]==0)
            {
                vis[nx][ny]=1;
                ans+=rec(nx,ny,ex,ey,r,c,(grid[nx][ny]==0)?(ec-1):ec,vis,grid);
                vis[nx][ny]=0;
            }
        }
        return ans;
    }
    public int uniquePathsIII(int[][] grid) {
        int sx=-1,sy=-1,ex=-1,ey=-1,ec=0;
        int r=grid.length,c=grid[0].length;
        int vis[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(grid[i][j]==1)
                {
                    sx=i;
                    sy=j;
                }
                else if(grid[i][j]==2)
                {
                    ex=i;
                    ey=j;
                }
                else if(grid[i][j]==0)
                {
                   ec+=1;
                }
            }
        }
        vis[sx][sy]=1;
        return rec(sx,sy,ex,ey,r,c,ec,vis,grid);
    }
}