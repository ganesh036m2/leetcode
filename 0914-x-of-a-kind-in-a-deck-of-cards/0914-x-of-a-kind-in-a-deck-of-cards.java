class Solution {
    public int gcd(int a, int b) 
    {
    return b == 0 ? a : gcd(b, a % b);
    }
    public boolean hasGroupsSizeX(int[] deck) {
        if(deck.length==1)
        {
             return false;
        }
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<deck.length;i++)
        {
            h.put(deck[i],h.getOrDefault(deck[i],0)+1);
        }
        int a=0;
        for (int count : h.values()) 
        {
            a=gcd(a,count);
        }
        return a>=2;
    }
}