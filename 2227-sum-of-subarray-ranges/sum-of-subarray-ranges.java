class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int ma=nums[i],mi=nums[i];
            for(int j=i;j<n;j++)
            {
                ma=Math.max(ma,nums[j]);
                mi=Math.min(mi,nums[j]);
                ans+=(ma-mi);
            }
        }
        return ans;
    }
}