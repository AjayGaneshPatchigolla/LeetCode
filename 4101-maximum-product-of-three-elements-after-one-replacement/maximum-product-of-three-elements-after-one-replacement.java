class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        nums[i]=Math.abs(nums[i]);
        Arrays.sort(nums);
        // System.out.println(Arrays.toString(nums));
        long ans=nums[n-1];
        ans*=nums[n-2];
        ans*=100000;
        return ans;
    }
}