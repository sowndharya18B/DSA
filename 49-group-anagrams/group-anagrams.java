class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        LinkedHashMap<String,List<String>> map = new LinkedHashMap<>();
        for(String str:strs){
            char[] ch=str.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
}