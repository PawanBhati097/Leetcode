import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        List<Integer> rec = new ArrayList<>();

        for (String op : operations) {
            int n = rec.size();
            if (op.equals("+")) {
                rec.add(rec.get(n - 1) + rec.get(n - 2));
            } else if (op.equals("D")) {
                rec.add(rec.get(n - 1) * 2);
            } else if (op.equals("C")) {
                rec.remove(n - 1);
            } else {
                rec.add(Integer.parseInt(op));
            }
        }

        int sum = 0;
        for (int score : rec) {
            sum += score;
        }
        return sum;
    }
}
