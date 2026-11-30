
import java.util.*;

class Solution {
    private int[][] memo;
    private String ring, key;
    private int n;

    public int findRotateSteps(String ring, String key) {
        this.ring = ring;
        this.key = key;
        this.n = ring.length();

        memo = new int[n][key.length()];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dp(0, 0);
    }

    private int dp(int pos, int idx) {
        if (idx == key.length()) {
            return 0;
        }

        if (memo[pos][idx] != -1) {
            return memo[pos][idx];
        }

        int minSteps = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (ring.charAt(i) == key.charAt(idx)) {
                int clockwise = Math.abs(i - pos);
                int rotate = Math.min(clockwise, n - clockwise);

                int total = rotate + 1 + dp(i, idx + 1);
                minSteps = Math.min(minSteps, total);
            }
        }

        return memo[pos][idx] = minSteps;
    }
}
