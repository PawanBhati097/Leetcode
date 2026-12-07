class Solution {
    public String firstPalindrome(String[] str) {
        for (int i = 0; i < str.length; i++) {
            if (palindrome(str[i])) {
                return str[i];
            }
        }
        return "";
    }

    public static boolean palindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
