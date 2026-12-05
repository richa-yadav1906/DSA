
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int start = 1;
        int end = 0;

        for (int i = 0; i < piles.length; i++) {
            end = Math.max(end, piles[i]);
        }

        int ans = end;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            long totalTime = 0;

            for (int i = 0; i < piles.length; i++) {

                totalTime += (piles[i] - 1) / mid + 1;
            }

            if (totalTime <= h) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }
}
