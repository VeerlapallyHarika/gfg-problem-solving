class Solution {
    public static int getMaxArea(int arr[]) {
        int n = arr.length;
        int maxarea = 0;
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : arr[i];
            while (!s.isEmpty() && h < arr[s.peek()]) {
                int height = arr[s.pop()];
                int width = s.isEmpty() ? i : i - s.peek() - 1;
                int area = height * width;
                maxarea = Math.max(maxarea, area);
            }
            s.push(i);
        }
        return maxarea;
    }
}