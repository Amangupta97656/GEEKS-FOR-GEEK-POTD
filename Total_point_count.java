class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n];

        for (int[] in : intervals) {
            int l = in[0];
            int r = in[1];
            int val = in[2];

            diff[l] += val;

            if (r + 1 < n) {
                diff[r + 1] -= val;
            }
        }

        int[] ans = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            ans[i] = sum;
        }

        return ans;
    }
}