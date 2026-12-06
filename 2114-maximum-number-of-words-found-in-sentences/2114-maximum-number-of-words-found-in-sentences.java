class Solution {
    public int mostWordsFound(String[] sentences) {
        int m = 0;
        for (String s : sentences) {
            int c = 1;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == ' ') {
                    c++;
                }
            }
            if (c > m) {
                m = c;
            }
        }
        return m;
    }
}
