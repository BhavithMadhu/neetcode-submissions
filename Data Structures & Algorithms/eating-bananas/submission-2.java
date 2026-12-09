
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];

        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }

        int low = 1;
        int ans = max;

        while (low <= max) {
            int mid = low + (max - low) / 2;
            long hrs = 0;

            for (int i = 0; i < piles.length; i++) {
                hrs += (piles[i] + (long) mid - 1) / mid;
            }

            if (hrs <= h) {
                ans = mid;
                max = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
