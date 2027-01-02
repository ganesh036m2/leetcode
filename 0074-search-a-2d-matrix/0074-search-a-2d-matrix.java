class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int r1=0,r2=0;
        int c1=0,c2=0;
        for(int i=0;i<m;i++)
        {
            if(target >=matrix[i][0] && i>0)
            {
                r1=i;
                r2=i-1;
            }
        }
        for(int i=0;i<n;i++)
        {
            if(matrix[r1][i]==target || matrix[r1][i]==target)
            {
                   return true;
            }
        }
        return false;
    }
}