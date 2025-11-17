class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        if(strs.length==1)
        {
            List<String> nap = new ArrayList<>();
            nap.add(strs[0]);  
            res.add(nap);
            return res;
        }

        HashMap<String , List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++)
        {
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            String current = new String(c);

            if(map.containsKey(current))
            {
                List<String> temp = map.get(current);
                temp.add(strs[i]);
                map.put(current,temp);
            }
            else
            {
                List<String> temp = new ArrayList<>();
                temp.add(strs[i]);
                map.put(current,temp);
            }
        }
        
        for(String s : map.keySet())
        {
            res.add(map.get(s));
        }
            
        return res;
    }
}
