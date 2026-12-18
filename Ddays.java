class Solution {
    boolean check(int[] arr, int days, int cap) {
        int load = 0, d = 1;

        for (int i = 0; i < arr.length; i++) {
            if (load + arr[i] > cap) {
                d++;
                load = arr[i];
            } else {
                load += arr[i];
            }
        }
        return d <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int i = 0; i < weights.length; i++) {
            low = Math.max(low, weights[i]);
            high += weights[i];
        }

        while (low < high) {
            int mid = low + (high - low) / 2;
            boolean isPossible = check(weights, days, mid);

            if (isPossible) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
