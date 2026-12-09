class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) 
    {
        boolean[][] map = new boolean[128][128];
        int n = s.length();
        int m = sub.length();
        // String[] str = new String[n-m+1];
        for(int i=0;i<mappings.length;i++)
        {
            map[mappings[i][0]][mappings[i][1]] = true; 
        }
        int i = 0;
        int j = m-1;
        int l  = 0;
        int cnt = 0;
        int flag = 0;
       
        while(j<n)
        {
            l = 0;
            cnt = 0;
            flag = 0;
            for(int k=i;k<=j;k++)
            {
                flag = 0;
                if(s.charAt(k)!=sub.charAt(l))
                {
                   if(map[sub.charAt(l)][s.charAt(k)])
                        cnt++;
                    else
                        break;
                }
                else
                {
                    cnt++;
                }
                l++;
            }
            if(cnt==m)
                return true;
            i++;
            j++;
        }

        return false;
    }
}