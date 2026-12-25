class Solution {
    public int evaluatePostfix(String[] arr) {
        Stack<Integer> st = new Stack<>();
        for (String t : arr) {
            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("^")) {
                int b = st.pop();
                int a = st.pop();
                if (t.equals("+")) st.push(a + b);
                else if (t.equals("-")) st.push(a - b);
                else if (t.equals("*")) st.push(a * b);
                else if (t.equals("/")) st.push(Math.floorDiv(a, b));
                else st.push((int) Math.pow(a, b));
            } else st.push(Integer.parseInt(t));
        }
        return st.peek();
    }
}