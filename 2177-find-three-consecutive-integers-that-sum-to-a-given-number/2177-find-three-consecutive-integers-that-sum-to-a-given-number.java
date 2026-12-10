class Solution {
    public long[] sumOfThree(long num) {
      long a[] =new long[3];
      long m =(num/3)-1;
      if(num>=15 && num%3==0)
      {
      a[0]=m;
      a[1]=m+1;
      a[2]=m+2;
      }
      else if(num<=4 && num%3==0)
      {
        a[0]=m;
        a[1]=m+1;
        a[2]=m+2;
      }
      else 
      {
         
         return new long[0];
      }
      return a;
    }
}