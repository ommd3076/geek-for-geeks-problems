import java.util.Arrays;

class Solution {
    public int findMinDiff(int[] arr, int m) {
        if (arr == null || m < 0) return -1;
        int n = arr.length;
        if (m == 0 || n == 0) return 0;
        if (n < m) return -1;

        Arrays.sort(arr);
        long minDiff = Long.MAX_VALUE;

        for (int i = 0; i + m - 1 < n; i++) {
            long diff = (long) arr[i + m - 1] - arr[i];
            minDiff = Math.min(minDiff, diff);
        }

        return (int) minDiff;
    }
}
