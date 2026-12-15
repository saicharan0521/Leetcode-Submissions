class Solution {
    int indx;
    public int scoreOfParentheses(String s) 
    {
        indx = 0;
        return solve(s);
    }

    int solve(String s)
    {
        if(indx>=s.length())
            return 0;
        int sum = 0;
        while(indx<s.length()&&s.charAt(indx)!=')')
        {
            if(s.charAt(indx)=='(')
            {
                indx++;
                if(s.charAt(indx)==')')
                {
                    sum=sum+1;
                }
                else
                {
                    sum+=2*solve(s);
                }
            }
            indx++;
        }
        return sum;
    }
}