class Solution {
    private int count(String text,String target)
    {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(target, index)) != -1) {
            count++;
            index += target.length();
        }
        return count;
    }
    public int minimumBuckets(String s) {
        int ans=count(s,"H.H");
        s=s.replace("H.H","#");
        int n=s.length();
        char[] arr=s.toCharArray();
        for(int i=1;i<n-1;i++)
        {
            if(arr[i]=='.' && arr[i-1]=='H' && arr[i+1]=='H')
            {
                arr[i]='F';
                ans+=1;
            }
        }
        for(int i=0;i<n;i++)
        {
            if(arr[i]=='H')
            {
                boolean flag=false;
                if(((i-1)>=0 && arr[i-1]=='F') || ((i+1)<n && arr[i+1]=='F'))
                continue;
                if((i-1)>=0 && (arr[i-1]=='F' || arr[i-1]=='.'))
                {
                    if(arr[i-1]=='.')
                    arr[i-1]='F';
                    flag=true;
                    ans+=1;
                }
                else if((i+1)<n && (arr[i+1]=='F' || arr[i+1]=='.'))
                {
                    if(arr[i+1]=='.')
                    arr[i+1]='F';
                    flag=true;
                    ans+=1;
                }
                if(!flag)
                return -1;
            }
        }
        return ans;
    }
}