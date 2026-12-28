class Solution {
    public int heightChecker(int[] heights) {
        int[] cnt = new int[101];
        for (int h : heights) cnt[h]++;

        int ans = 0, i = 0;
        for (int h = 1; h <= 100; h++) {
            while (cnt[h]-- > 0) {
                if (heights[i++] != h) ans++;
            }
        }
        return ans;
    }
}
