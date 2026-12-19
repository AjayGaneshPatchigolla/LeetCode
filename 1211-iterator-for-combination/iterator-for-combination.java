class CombinationIterator {
    private List<String> combinations;
    private int curr;
    private void rec(int ind,String s,int l,String tmp)
    {
        if(tmp.length()==l)
        {
            combinations.add(tmp);
            return;
        }
        if(ind>=s.length())
        return;
        rec(ind+1,s,l,tmp+s.charAt(ind));
        rec(ind+1,s,l,tmp);
    }
    public CombinationIterator(String characters, int combinationLength) {
        combinations=new ArrayList<>();
        curr=0;
        rec(0,characters,combinationLength,"");
    }
    
    public String next() {
        // System.out.println(combinations.get(curr));
        return combinations.get(curr++);
    }
    
    public boolean hasNext() {
        return curr<combinations.size();
    }
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */