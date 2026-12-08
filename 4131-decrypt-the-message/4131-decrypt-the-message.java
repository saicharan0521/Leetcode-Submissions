class Solution {
    public String decryptMessage(String s) {
        String[] str = s.split(" ");
        StringBuilder res = new StringBuilder("");

        for(int i=0;i<str.length;i++)
        {
            int hash = str[i].indexOf('#');
            int n = str[i].length();
            int val = Integer.parseInt(str[i].substring(hash+1));
            if(res.length()!=0)
                res.append(' ');
            for(int j=0;str[i].charAt(j)!='#';j++)
            {
                char ch = (char)('a'+(str[i].charAt(j)-'a'-(val%26)+26)%26);
                res.append(ch);
            }
        }
        return res.toString();
    }
}