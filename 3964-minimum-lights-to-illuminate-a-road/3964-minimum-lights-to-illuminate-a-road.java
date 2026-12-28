class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int additionalBulbs = 0;
        int activeLights = 0;
        int i = 0;

        while (i < n) {
            activeLights += diff[i];

            if (activeLights > 0) {
                i++;
            } else {
                additionalBulbs++;
                
                // Placing a bulb at i + 1 covers indices i, i + 1, and i + 2.
                // Advance activeLights through the skipped indices so the prefix sum stays accurate.
                if (i + 1 < n) activeLights += diff[i + 1];
                if (i + 2 < n) activeLights += diff[i + 2];
                
                i += 3;
            }
        }

        return additionalBulbs;
    }
}
