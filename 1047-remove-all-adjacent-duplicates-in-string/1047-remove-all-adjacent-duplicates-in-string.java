class Solution {
    public String removeDuplicates(String s) 
    {
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder("");
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(!st.isEmpty()&&ch==st.peek())
            {
                st.pop();
            }
            else
            {
                st.push(ch);
            }
        }    
        while(!st.isEmpty())
        {
           str = str.append(st.pop());
        }

        return str.reverse().toString();

    }
}