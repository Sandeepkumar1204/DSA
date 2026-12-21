class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // Max consecutive digits is 3 (up to 999), so diff ranges from -999 to +999
        memo = new Boolean[n + 1][m + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        // Base case: both strings fully traversed
        if (i == n && j == m) {
            return diff == 0;
        }

        // Offset diff by 1000 to handle negative values as valid array indices
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> expand consecutive digits into possible lengths
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> expand consecutive digits and subtract from diff
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: Neither is a digit, and diff == 0 -> characters must match directly
        else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }
        // Case 4: diff > 0 -> s1 has extra wildcard characters; consume one letter from s2
        else if (diff > 0) {
            if (j < m) {
                res = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
        // Case 5: diff < 0 -> s2 has extra wildcard characters; consume one letter from s1
        else {
            if (i < n) {
                res = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
