class Solution {
    public int firstUniqueFreq(int[] nums) {
        HashMap<Integer,Integer> ec=new HashMap<>();
        HashMap<Integer,Integer> fc=new HashMap<>();
        for(int i: nums)
        ec.put(i,ec.getOrDefault(i,0)+1);
        for(int i: ec.values())
        fc.put(i,fc.getOrDefault(i,0)+1);
        for(int i: nums)
        {
            if(fc.get(ec.get(i))==1)
            return i;
        }
        return -1;
    }
}