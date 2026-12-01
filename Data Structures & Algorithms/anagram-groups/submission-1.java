class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        List<Integer> addedToSub = new ArrayList<>();
        for(int i=0; i < strs.length; i++) {
            List<String> sub = new ArrayList<>();
            if(addedToSub.contains(i)) continue;
            for(int j = i+1; j < strs.length; j++) {
                if(isAnagram(strs[i], strs[j])) {
                    sub.add(strs[j]);
                    addedToSub.add(j);
                }
            }
            sub.add(strs[i]);
            result.add(sub);
        }
        return result;
    }
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();
        Arrays.sort(schar);
        Arrays.sort(tchar);
        return Arrays.equals(schar, tchar);        
    }
}
