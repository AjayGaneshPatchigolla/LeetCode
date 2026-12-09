class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> hm=new HashMap<>();
        for(char c[]: mappings)
        {
            if(!hm.containsKey(c[0]))
            hm.put(c[0],new HashSet<>());
            hm.get(c[0]).add(c[1]);
        }
        int l=s.length(),sl=sub.length();
        for(int i=0;i<l-sl+1;i++)
        {
            char c1=s.charAt(i),c2=sub.charAt(0);
            if(c1==c2 || (hm.containsKey(c2) && hm.get(c2).contains(c1)))
            {
                int x=i+1,y=1;
                while(x<l && y<sl)
                {
                    c1=s.charAt(x);
                    c2=sub.charAt(y);
                    if(c1==c2 || (hm.containsKey(c2) && hm.get(c2).contains(c1)))
                    {
                        x+=1;
                        y+=1;
                    }
                    else
                    break;
                }
                if(y==sl)
                return true;
            }
        }
        return false;
    }
}