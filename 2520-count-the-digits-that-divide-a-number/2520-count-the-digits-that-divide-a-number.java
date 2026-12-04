class Solution {
    public int countDigits(int num) {
        int temp = num;
        int cnt = 0;

        while (temp > 0) {
            int digit = temp % 10;
            if (canDivide(num, digit)) {
                cnt++;
            }
            temp /= 10;
        }

        return cnt;
    }

    public static boolean canDivide(int num, int digit) {
        return digit != 0 && num % digit == 0;
    }
}
