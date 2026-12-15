class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        boolean [] a=new boolean[nums.length];
        Arrays.fill(a,false);
        String c="";
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(!a[nums[i]-1])
            {
                a[nums[i]-1]=true;
            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!a[i])
            {
                ans.add(i+1);
            }
        }
        return ans;
    }
}