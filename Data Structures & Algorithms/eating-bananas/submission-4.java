class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = piles[0];

        for (int pile : piles) {
            r = Math.max(r, pile);
        }

        int result = r;
        while (l <= r) {
            int mid = l + (r - l) / 2;

            // mid = 2

            int hours = 0;
            for (int pile : piles) {
                hours += Math.ceil((double) pile / mid);
            }

            if (hours <= h) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return result;
    }
}
