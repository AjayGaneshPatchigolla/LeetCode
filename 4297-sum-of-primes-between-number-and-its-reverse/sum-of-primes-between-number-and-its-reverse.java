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
    public int sumOfPrimesInRange(int n) {
        int rev=0,tmp=n,ans=0;
        while(n>0)
        {
            rev=rev*10+n%10;
            n/=10;
        }
        for(int i=Math.min(tmp,rev);i<=Math.max(tmp,rev);i++)
        {
            if(isPrime(i))
            ans+=i;
        }
        return ans;
    }
}