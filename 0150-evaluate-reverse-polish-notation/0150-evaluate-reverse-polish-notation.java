class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> s=new ArrayDeque<>();
        for(String token:tokens)
        {
            if(token.equals("+") || token.equals("-")  || token.equals("*") || token.equals("/") )
            {
                int b=s.pop();
                int a=s.pop();
                if(token.equals("+"))
                {
                   s.push(a+b);
                }
                else if(token.equals("-"))
                {
                   s.push(a-b);
                }
                else if(token.equals("*"))
                {
                   s.push(a*b);
                }
                else if(token.equals("/"))
                {
                   s.push(a/b);
                }
            }
            else
            {
                s.push(Integer.parseInt(token));
            }
        }
        return s.pop();
    }
}