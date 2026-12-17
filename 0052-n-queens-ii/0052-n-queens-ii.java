class Solution {
    boolean[] col, d1, d2;

    public int totalNQueens(int n) {
        col = new boolean[n];
        d1 = new boolean[2 * n];
        d2 = new boolean[2 * n];

        return solve(0, n);
    }

    int solve(int row, int n) {
        if (row == n) return 1;

        int count = 0;

        for (int j = 0; j < n; j++) {
            int a = row + j;
            int b = row - j + n;

            if (col[j] || d1[a] || d2[b])
                continue;

            col[j] = d1[a] = d2[b] = true;

            count += solve(row + 1, n);

            col[j] = d1[a] = d2[b] = false;
        }

        return count;
    }
}