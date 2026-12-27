class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> list = new HashMap<>();
        for(String str : strs) {
            char[] charrArr = str.toCharArray();
            Arrays.sort(charrArr);
            String key = String.valueOf(charrArr);
            if(!list.containsKey(key)) {
                list.put(key,new ArrayList<>());
            }
            list.get(key).add(str);
        }
        return new ArrayList<>(list.values());
    }
}
