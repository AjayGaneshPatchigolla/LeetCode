class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int r=mat.length,c=mat[0].length;
        for(int i=0;i<r;i++)
        {
            int x=i,y=0,ind=0;
            List<Integer> tmp=new ArrayList<>();
            while(x<r && y<c)
                tmp.add(mat[x++][y++]);
            Collections.sort(tmp);
            x=i;y=0;
            while(x<r && y<c)
            mat[x++][y++]=tmp.get(ind++);
        }
        for(int j=0;j<c;j++)
        {
            int x=0,y=j,ind=0;
            List<Integer> tmp=new ArrayList<>();
            while(x<r && y<c)
                tmp.add(mat[x++][y++]);
            Collections.sort(tmp);
            x=0;y=j;
            while(x<r && y<c)
            mat[x++][y++]=tmp.get(ind++);
        }
        return mat;
    }
}