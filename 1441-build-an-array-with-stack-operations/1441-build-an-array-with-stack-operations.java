class Solution {
    public List<String> buildArray(int[] target, int n) {
        List <String> a=new ArrayList<>();
        int i=1;
        for(int num:target)
        {
            while(i<num)
            {
                a.add("Push");
                a.add("Pop");
                i++;
            }
            a.add("Push");
            i++;
        }
        return a;
    }
}