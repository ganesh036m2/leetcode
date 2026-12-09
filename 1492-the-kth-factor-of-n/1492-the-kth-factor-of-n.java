class Solution {
    public int kthFactor(int n, int k) {
        int m=(int)Math.sqrt(n);
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=1;i<=m;i++)
        {
            if(n%i==0)
            {
                if(i==n/i)
                {
                    a.add(i);
                }
                else
                {
                a.add(i);
                a.add(n/i);
                }
            }
        }
        Collections.sort(a);
        if(a.size()>=k)
        {
          return a.get(k-1);
        }
        return -1;
    }
}