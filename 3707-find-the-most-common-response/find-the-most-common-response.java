class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String,Integer> hm=new HashMap<>();
        for(List<String> i: responses)
        {
            HashSet<String> hs=new HashSet<>();
            for(String j: i)
            {
                if(!hs.contains(j))
                {
                    hs.add(j);
                    hm.put(j,hm.getOrDefault(j,0)+1);
                }
            }
        }
        int mv=0;
        for(int i: hm.values())
        mv=Math.max(mv,i);
        String res="";
        for(String i: hm.keySet())
        {
            if(hm.get(i)==mv)
            {
                if(res.equals(""))
                res=i;
                else if(i.compareTo(res)<0)
                res=i;
            }
        }
        return res;
    }
}