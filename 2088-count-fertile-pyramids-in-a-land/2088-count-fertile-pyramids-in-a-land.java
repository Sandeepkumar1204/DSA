class Solution {
    public int countPyramids(int[][] grid) {
        int rows = grid.length, cols = grid[0].length, total = 0;
        int[][] memo = new int[rows][cols];
        for (int r = rows - 1; r >= 0; r--)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == 1) {
                    memo[r][c] = (r < rows - 1 && c > 0 && c < cols - 1) ? 1 + Math.min(memo[r + 1][c], Math.min(memo[r + 1][c - 1], memo[r + 1][c + 1])) : 1;
                    total += memo[r][c] - 1;
                }
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++) {
                memo[r][c] = 0;
                if (grid[r][c] == 1) {
                    memo[r][c] = (r > 0 && c > 0 && c < cols - 1) ? 1 + Math.min(memo[r - 1][c], Math.min(memo[r - 1][c - 1], memo[r - 1][c + 1])) : 1;
                    total += memo[r][c] - 1;
                }
            }
        return total;
    }
}
