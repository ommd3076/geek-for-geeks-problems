public class Solution {
    // Driver calls: sln.findPages(arr, k)
    public int findPages(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) return -1;

        long low = arr[0];
        long high = 0;
        for (int pages : arr) {
            low = Math.max(low, pages);
            high += pages;
        }

        long result = -1;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isPossible(arr, k, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) result;
    }

    private boolean isPossible(int[] arr, int k, long maxPages) {
        int count = 1;
        long currentSum = 0;
        for (int pages : arr) {
            if (pages > maxPages) return false;
            if (currentSum + pages > maxPages) {
                count++;
                currentSum = pages;
                if (count > k) return false;
            } else {
                currentSum += pages;
            }
        }
        return true;
    }
}
