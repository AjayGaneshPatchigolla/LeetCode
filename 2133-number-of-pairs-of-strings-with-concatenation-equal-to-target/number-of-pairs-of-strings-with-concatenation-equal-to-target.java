class Solution {
    public int numOfPairs(String[] nums, String target) {
        int ans=0,n=nums.length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i!=j){
                StringBuilder sb=new StringBuilder(nums[i]);
                sb.append(nums[j]);
                if(sb.toString().equals(target)) 
                ans+=1;         
                }      
            }
        }
        return ans;
    }
}