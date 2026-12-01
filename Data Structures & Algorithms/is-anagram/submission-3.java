class Solution {
    public boolean isAnagram(String s, String t) {
        char[] schars = s.toCharArray();
        char[] tchars = t.toCharArray();
        Arrays.sort(schars);
        Arrays.sort(tchars);

        String ss = new String(schars);
        String tt = new String(tchars);
        return ss.equals(tt);
    }
}
