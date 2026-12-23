
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int start = 1;
        int end = 0;
        int ans = 0;

        // Find maximum pile
        for (int i = 0; i < piles.length; i++) {
            end = Math.max(end, piles[i]);
        }

        // Binary Search
        while (start <= end) {

            int mid = start + (end - start) / 2;

            long total_time = 0;

            // Calculate total hours
            for (int i = 0; i < piles.length; i++) {

                total_time += piles[i] / mid;

                if (piles[i] % mid != 0) {
                    total_time++;
                }
            }

            if (total_time > h) {
                start = mid + 1;
            }
            else {
                ans = mid;
                end = mid - 1;
            }
        }

        return ans;
    }
}
