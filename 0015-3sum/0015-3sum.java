class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }
            int target=-1*nums[i];
            int s=i+1;
            int e=nums.length-1;
            while(s<e)
            {
                int sum=nums[s]+nums[e];
                if(sum==target)
                {
                    ans.add(List.of(nums[s],nums[e],nums[i]));
                    s++;
                    e--;
                    while(s<e && nums[s]==nums[s-1])
                    {
                        s++;
                    }
                    while(s<e && nums[e]==nums[e+1])
                    {
                        e--;
                    }
                }
                else if(sum<target)
                {
                    s++;
                }
                else
                {
                    e--;
                }
            }
        }
        return ans;
    }
}
