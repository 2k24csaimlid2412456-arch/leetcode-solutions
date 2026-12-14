class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        dp[r][c] = 1 + Math.min(
                            dp[r + 1][c - 1],
                            Math.min(dp[r + 1][c], dp[r + 1][c + 1])
                        );
                    } else {
                        dp[r][c] = 1;
                    }
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }

        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        inv[r][c] = 1 + Math.min(
                            inv[r - 1][c - 1],
                            Math.min(inv[r - 1][c], inv[r - 1][c + 1])
                        );
                    } else {
                        inv[r][c] = 1;
                    }
                    if (inv[r][c] > 1) {
                        total += inv[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}
