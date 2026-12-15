class Pair
{
    int x,y;
    Pair(int a,int b)
    {
        x=a;
        y=b;
    }
}
class Solution {
    static ArrayList<Pair> ar;
    static Pair t;
    static void bfs(int x,int y,int land[][],int v[][],int r,int c)
    {
        if(t.x+t.y<=x+y)
        {
            t.x=x;
            t.y=y;
        }
        v[x][y]=1;
        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};
        for(int i=0;i<4;i++)
        {
            int j=x+dx[i];
            int k=y+dy[i];
            if(j>=0 && j<r && k>=0 && k<c && v[j][k]==0 && land[j][k]==1)
            {
                bfs(j,k,land,v,r,c);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        ar=new ArrayList<>();
        int r=land.length,c=land[0].length;
        int v[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(v[i][j]==0 && land[i][j]==1)
                {
                    t=new Pair(0,0);
                    ar.add(new Pair(i,j));
                    bfs(i,j,land,v,r,c);
                    ar.add(t);
                }
            }
        }
        int ans[][]=new int[ar.size()/2][4];
        int j=0;
        for(int i=0;i<ar.size();i+=2)
        {
            ans[j][0]=ar.get(i).x;
            ans[j][1]=ar.get(i).y;
            ans[j][2]=ar.get(i+1).x;
            ans[j++][3]=ar.get(i+1).y;
        }
        return ans;
    }
}