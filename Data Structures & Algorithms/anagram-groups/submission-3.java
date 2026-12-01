class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> map = new HashMap<>();
        for(String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String news = new String(chars);

            if(!map.containsKey(news)) {
                map.put(news, new ArrayList<>());
            }

            map.get(news).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
