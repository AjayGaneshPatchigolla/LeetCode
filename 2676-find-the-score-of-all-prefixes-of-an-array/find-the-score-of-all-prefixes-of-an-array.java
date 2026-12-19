class Solution {
    public long[] findPrefixScore(int[] nums) {
        int msf=nums[0],n=nums.length;
        long ans[]=new long[n];
        ans[0]=nums[0]*2;
        for(int i=0;i<n;i++)
        {
            msf=Math.max(nums[i],msf);
            nums[i]+=msf;
            if(i>=1)
            ans[i]=ans[i-1]+nums[i];
        }
        return ans;
    }
}