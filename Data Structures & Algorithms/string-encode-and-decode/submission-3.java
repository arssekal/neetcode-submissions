class Solution {

    public String encode(List<String> strs) {
        String result = "";
        for(String s : strs) {
            result += s.length() + "#" + s;
        }
        return result;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while(i < str.length()) {
            int j = i;
            while(str.charAt(j) != '#') {
                j++;
            }
            int taille = Integer.parseInt(str.substring(i, j));
            String item = str.substring(j + 1, j + 1 + taille);
            result.add(item);
            i = j + 1 + taille;
        }
        return result;
    }
}