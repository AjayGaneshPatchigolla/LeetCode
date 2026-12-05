class Solution {
    private double distance(int x1,int y1,int x2,int y2)
    {
        return Math.pow(y2-y1,2)+Math.pow(x2-x1,2);
    }
    public int[] countPoints(int[][] points, int[][] queries) {
        int n=queries.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int cnt=0;
            for(int j[]: points)
            {
                if(distance(queries[i][0],queries[i][1],j[0],j[1])<=queries[i][2]*queries[i][2])
                cnt+=1;
            }
            ans[i]=cnt;
        }
        return ans;
    }
}