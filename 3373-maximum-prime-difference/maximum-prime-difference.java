class Solution {
    private boolean isPrime(int n)
    {
        if(n<2)
        return false;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            return false;
        }
        return true;
    }
    public int maximumPrimeDifference(int[] nums) {
        int n=nums.length;
        int lmi=-1,rmi=-1;
        for(int i=0;i<n;i++)
        {
            if(isPrime(nums[i]))
            {
                lmi=i;
                break;
            }
        }
        for(int i=n-1;i>=0;i--)
        {
            if(isPrime(nums[i]))
            {
                rmi=i;
                break;
            }
        }
        return rmi-lmi;
    }
}