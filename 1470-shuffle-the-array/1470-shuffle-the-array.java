class Solution {
    public int[] shuffle(int[] nums, int n) {
       int [] a=new int[n];
       int [] b=new int[n];
       for(int i=0;i<n;i++)
       {
        a[i]=nums[i];
        b[i]=nums[i+n];
       }
       int [] ans=new int[2*n];
       int j=0;
       for(int i=0;i<2*n;i+=2)
       {
          ans[i]=a[j];
          ans[i+1]=b[j];
          j++;
       }
       return ans;
    }
}