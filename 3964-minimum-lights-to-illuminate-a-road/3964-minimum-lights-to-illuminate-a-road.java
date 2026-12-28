class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }

        int coverage = 0;
        int darkStreak = 0;
        int addedBulbs = 0;

        for (int x : diff) {
            coverage += x;
            if (coverage == 0) {
                darkStreak++;
            } else {
                addedBulbs += (darkStreak + 2) / 3;
                darkStreak = 0;
            }
        }

        addedBulbs += (darkStreak + 2) / 3;
        return addedBulbs;
    }
}
