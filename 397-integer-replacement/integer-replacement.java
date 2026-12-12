class Solution {
    public int integerReplacement(int n) {
        if(n==Integer.MAX_VALUE)
            return 32;
        if(n==1)
            return 0;
        int ans=Integer.MAX_VALUE;
        if(n%2==0)
        ans=Math.min(ans,1+integerReplacement(n/2));
        else
        {
            ans=Math.min(ans,Math.min(1+integerReplacement(n+1),1+integerReplacement(n-1)));
        }
        return ans;
    }
}