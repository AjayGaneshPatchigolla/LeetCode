class Solution {
    public int minSteps(String s, String t) {
        int f[]=new int[26];
        for(int i=0;i<s.length();i++)
        f[s.charAt(i)-'a']+=1;
        for(int i=0;i<t.length();i++)
        f[t.charAt(i)-'a']-=1;
        int ans=0;
        for(int i=0;i<26;i++)
        ans+=Math.abs(f[i]);
        return ans;
    }
}