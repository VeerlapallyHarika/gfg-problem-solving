import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> fibonacciNumbers(int n) {
        ArrayList<Integer> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        if (n == 1) {
            res.add(0);
            return res;
        }
        if (n == 2) {
            res.add(0);
            res.add(1);
            return res;
        }
        res = fibonacciNumbers(n - 1);
        int next = res.get(res.size() - 1) + res.get(res.size() - 2);
        res.add(next);
        return res;
    }
}