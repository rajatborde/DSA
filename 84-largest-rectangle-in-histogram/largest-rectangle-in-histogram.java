class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        // Stack stores indices of the histogram bars in increasing order of height
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            // Use 0 as a sentinel height at the end to flush remaining bars in the stack
            int currentHeight = (i == n) ? 0 : heights[i];

            // Pop from stack while the current bar is shorter than the bar at the stack's top
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                
                // If stack is empty, the popped bar was the smallest so far, so width extends to index 0
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        return maxArea;
    }
}