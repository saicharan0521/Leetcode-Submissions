class Solution {

    List<Integer> rank;
    List<Integer> parent;
    void initialization(int n)
    {
        rank = new ArrayList<>();
        parent = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            parent.add(i);
            rank.add(0);
        }
    }

    int findParent(int u)
    {
        if(u==parent.get(u))
            return u;
        int par = findParent(parent.get(u));
        parent.set(u,par);
        return par;
    }

    void unionByRank(int u,int v)
    {
        int parU = findParent(u);
        int parV = findParent(v);

        if(parU==parV)
            return;

        if(rank.get(parU)<rank.get(parV))
        {
            parent.set(parU,parV);
        }

        else if(rank.get(parU)>rank.get(parV))
        {
            parent.set(parV,parU);
        }

        else
        {
            parent.set(parU,parV);
            rank.set(parV,rank.get(parV)+1);
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) 
    {
        initialization(s.length());
        for(int i=0;i<pairs.size();i++)
        {
            unionByRank(pairs.get(i).get(0),pairs.get(i).get(1));
        }
        Map<Integer,PriorityQueue<Character>> map = new HashMap<>();

        for(int i=0;i<parent.size();i++)
        {
            int par = findParent(i);
            map.putIfAbsent(par,new PriorityQueue<>());
            map.get(par).add(s.charAt(i));
        }

        StringBuilder str = new StringBuilder("");

        for(int i=0;i<s.length();i++)
        {
            int indx = findParent(i);
            char ch = map.get(indx).poll();
            str.append(ch);
        }

        return str.toString();
    }
}