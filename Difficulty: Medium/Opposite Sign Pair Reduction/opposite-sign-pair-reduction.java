class Solution {
    public ArrayList<Integer> reducePairs(int[] arr) {
        Stack<Integer> s = new Stack<>();

        for (int a : arr) {
            boolean destroyed = false;

            while (!s.isEmpty() && ((s.peek() > 0 && a < 0) || (s.peek() < 0 && a > 0))) {
                int top = s.peek();
                int absTop = Math.abs(top);
                int absA = Math.abs(a);

                if (absTop < absA) {
                    s.pop();
                } else if (absTop == absA) {
                    s.pop();
                    destroyed = true;
                    break;
                } else {
                    destroyed = true;
                    break;
                }
            }

            if (!destroyed) {
                s.push(a);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(s);
        return ans;
    }
}