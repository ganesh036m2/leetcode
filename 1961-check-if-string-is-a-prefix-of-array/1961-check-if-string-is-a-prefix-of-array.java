class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans[]=new String[words.length];
        ans[0]=words[0];
        for(int i=1;i<words.length;i++)
        {
            ans[i]=ans[i-1]+words[i];
        }
        for(int i=0;i<ans.length;i++)
        {
            if(ans[i].equals(s))
            {
                return true;
            }
        }
        return false;
    }
}