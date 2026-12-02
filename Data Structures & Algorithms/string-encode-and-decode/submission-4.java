class Solution {

    public String encode(List<String> strs) {
        // ["hi", "how", "are", "you"]
        String result = "";

        for(String s : strs) {
            int n = s.length();
            result += n + "#" + s;
        }
        return result;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();

        while(str != "") {
            int i = str.indexOf("#");
            int n = Integer.parseInt(str.substring(0, i));
            String term = str.substring(i+1, i+ 1 + n);
            str = str.substring(i+1+n);
            result.add(term);
        }
        return result;
    }
}
