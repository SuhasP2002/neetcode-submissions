class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        Map<String,List<String>> hMap = new HashMap<>();
        for(String s : strs)
        {
            char[] charArr = s.toCharArray();
            Arrays.sort(charArr);

            String str = new String(charArr);
            hMap.putIfAbsent(str,new ArrayList<>());
            hMap.get(str).add(s);
        }
        return new ArrayList<>(hMap.values());
    }
}
