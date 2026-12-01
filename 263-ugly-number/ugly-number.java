class Solution {
    private boolean isUglyPrime(int n)
    {
        if(n<=2 || n==3 || n==5)
        return false;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            return false;
        }
        return true;
    }
    public boolean isUgly(int n) {
        if(n<=0)return false;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
                if(isUglyPrime(i) || isUglyPrime(n/i))
                return false;
            }
        }
        if(isUglyPrime(n)) return false;
        return true;
    }
}