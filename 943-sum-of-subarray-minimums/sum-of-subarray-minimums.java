class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long ans = 0, MOD = 1_000_000_007;
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : arr[i]; 

            while (!st.isEmpty() && arr[st.peek()] >= cur) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                long count = (long) (mid - left) * (i - mid);
                ans = (ans + arr[mid] * count) % MOD;
            }
            st.push(i);
        }
        return (int) ans;
    }
}