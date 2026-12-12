class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        nums[i]=Math.abs(nums[i]);
        int fm=0,fmi=-1;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>fm)
            {
                fm=nums[i];
                fmi=i;
            }
        }
        int sm=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>sm && i!=fmi)
            sm=nums[i];
        }
        long ans=fm;
        ans*=sm;
        ans*=100000;
        return ans;
    }
}