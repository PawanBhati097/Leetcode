class Solution {
    public int maximumWealth(int[][] accounts) {
        int ans = 0;
        for (int[] a : accounts) {
            int sum = 0;
            for (int x : a) sum += x;
            if (sum > ans) ans = sum;
        }
        return ans;
    }
}
