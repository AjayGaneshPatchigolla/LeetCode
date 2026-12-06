class Solution {
    private StringBuilder repeat(int cnt,StringBuilder s)
    {
        StringBuilder res=new StringBuilder();
        for(int i=0;i<cnt;i++)
        res.append(s);
        return res;
    }
    private StringBuilder rec(int cnt,StringBuilder s)
    {
        StringBuilder res=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            char c=s.charAt(i);
            if(c>='a' && c<='z')
            res.append(c);
            else if(c>='1' && c<='9')
            {
                String tmp=c+"";
                int j=i+1;
                while(j<n)
                {
                    char tc=s.charAt(j);
                    if(tc=='[')
                    {
                        break;
                    }
                tmp+=s.charAt(j++);
                }
                j+=1;
                int bf=1;
                StringBuilder as=new StringBuilder();
                while(j<n)
                {
                    char tc=s.charAt(j);
                    if(tc==']')
                    bf-=1;
                    if(tc=='[')
                    bf+=1;
                    if(bf==0){
                    j+=1;
                    break;
                    }
                    as.append(s.charAt(j++));
                } 
                res.append(rec(Integer.parseInt(tmp),as));
                i=j-1;
            }
        }
        return repeat(cnt,res);
    }
    public String decodeString(String s) {
        return rec(1,new StringBuilder(s)).toString();
    }
}