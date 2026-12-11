class Solution {
    static List<String> ans;
    private void rec(int ind,int n,String tmp)
    {
        if(ind>=n)
        {
            ans.add(tmp);
            return;
        }
        if(ind>=1)
        {
            if(tmp.charAt(ind-1)!='0')
            rec(ind+1,n,tmp+"0");
        }
        else
        rec(ind+1,n,tmp+"0");
        rec(ind+1,n,tmp+"1");
    }
    public List<String> validStrings(int n) {
        ans=new ArrayList<>();
        rec(0,n,"");
        return ans;
    }
}