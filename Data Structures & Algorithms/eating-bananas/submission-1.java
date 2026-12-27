class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 1;

        for (int pile : piles) {
            r = Math.max(r, pile);
        }

        int result = r;
        while (l <= r) {
            int rate = l + (r - l) / 2;

            int hours = 0;
            for (int pile : piles) {
                hours += Math.ceil((double) pile / rate);
            }

            if (hours <= h) {
                result = rate;
                r = rate - 1;
            } else {
                l = rate + 1;
            }
        }

        return result;
    }
}
