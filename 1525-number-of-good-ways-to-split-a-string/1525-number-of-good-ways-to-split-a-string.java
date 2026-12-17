class Solution {
    public int numSplits(String s) {
        int n=s.length();
        char[] m=s.toCharArray();
        int [] p=new int [s.length()];
        int[] suffix = new int[n];
        Map<Character,Integer> a=new HashMap<>();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<m.length;i++)
        {
            char x=m[i];
            a.put(x,a.getOrDefault(x,0)+1);
            max=Math.max(max,a.size());
            p[i]=max;
        }
        Set<Character> rightSet = new HashSet<>();
        for (int i=n-1;i>=0;i--)
        {
            rightSet.add(s.charAt(i));
            suffix[i] = rightSet.size();
        }
        int ans=0;
        int l=p[p.length-1];
        for(int i=0;i<n-1;i++)
        {
            if(p[i]==suffix[i+1])
            {
                ans++;
            }
        }
        return ans;
    }
}