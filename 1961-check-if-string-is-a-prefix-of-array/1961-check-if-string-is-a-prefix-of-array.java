class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        int j = 0;
        for(int i=0;i<arr.length;i++)
        {
            for(int k=0;k<arr[i].length();k++)
            {
                if(j==s.length())
                    return false;
                if(s.charAt(j)!=arr[i].charAt(k))
                {
                    return false;
                }
                else
                    j++;
            }
            if(j==s.length())
                break;
        }
        

        return j==s.length();
    }
}