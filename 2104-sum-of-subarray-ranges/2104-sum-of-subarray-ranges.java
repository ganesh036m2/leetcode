class Solution {
    public long subArrayRanges(int[] nums) {
        long x=0;
        for(int i=0;i<nums.length;i++)
        {
            int mx=nums[i];
            int mn=nums[i];
            for(int j=i;j<nums.length;j++)
            {
               mn=Math.min(mn,nums[j]);
               mx=Math.max(mx,nums[j]);
               x+=(long) (mx-mn);
            }
        }
        return x;
    }
}