class Solution {
    public int firstMatchingIndex(String s) {
        int ans=0;
        int n=s.length();
        int flag=0;
        if(n==1)
        {
            return 0;
        }
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==s.charAt(n-i-1))
            {
                ans=i;
                flag=1;
                break;
            }
        }
        if(ans==0 && flag==0)
        {
            return -1;
        }
        return ans;
    }
}