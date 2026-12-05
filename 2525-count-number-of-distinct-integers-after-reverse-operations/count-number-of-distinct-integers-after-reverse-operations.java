class Solution {
    public int countDistinctIntegers(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i: nums)
        {
            int rev=0;
            hs.add(i);
            while(i>0)
            {
                int r=i%10;
                rev=rev*10+r;
                i/=10;
            }
            hs.add(rev);
        }
        return hs.size();
    }
}