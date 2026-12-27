class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 1;
        for (int i = 0; i < piles.length; i++) {
            r = Math.max(r, piles[i]);
        }

        int result = r;
        while (l <= r) {
            int k = l + (r - l) / 2;

            int hours = 0;
            for (int pile : piles) {
                hours += Math.ceil((double) pile / k);
            }

            if (hours <= h) {
                result = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return result;
    }
}
