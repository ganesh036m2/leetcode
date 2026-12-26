class Solution {
    public String intToRoman(int num) {
        int[] values={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] symbols={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb=new StringBuilder();
        Stack<Integer> stack=new Stack<>();
        int count=0;
        while(num>0) 
        {
            stack.push(num%10);
            num/=10;
            count++;
        }
        while(!stack.isEmpty())
        {
            count--;
            int value=stack.pop() * (int) Math.pow(10,count);
            for(int i=0;i<values.length;i++)
            {
               while(value>=values[i])
               {
                  value-=values[i];
                  sb.append(symbols[i]);
               }
            }
        }
        return sb.toString();
    }
}
