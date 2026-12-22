class Solution {
    public String stringHash(String s, int k) {
        StringBuilder ans=new StringBuilder();
        int n=s.length();
        int cc=0;
        for(int i=0;i<n;i++)
        {
            cc+=(s.charAt(i)-'a');
            if((i+1)%k==0)
            {
                ans.append((char)('a'+(cc%26)));
                cc=0;
            }
        }
        return ans.toString();
    }
}