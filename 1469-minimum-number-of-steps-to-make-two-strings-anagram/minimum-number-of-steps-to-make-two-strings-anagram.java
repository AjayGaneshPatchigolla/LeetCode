class Solution {
    public int minSteps(String s, String t) {
        int f[]=new int[26],cnt=0;
        for(int i=0;i<t.length();i++)
        f[t.charAt(i)-'a']+=1;
        for(int i=0;i<s.length();i++)
        {
            if(f[s.charAt(i)-'a']>=1)
            f[s.charAt(i)-'a']-=1;
            else
            cnt+=1;
        }
        return cnt;
    }
}