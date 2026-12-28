
class Solution {
    public int totalNQueens(int n) {

        return backtrack(0, new boolean[n], new boolean[2 * n],
                         new boolean[2 * n], n);
    }

    public int backtrack(int row, boolean[] col,
                         boolean[] diagonal1,
                         boolean[] diagonal2, int n) {

        if (row == n) {
            return 1;
        }

        int count = 0;

        for (int c = 0; c < n; c++) {

            int d1 = row - c + n;
            int d2 = row + c;

            if (col[c] || diagonal1[d1] || diagonal2[d2]) {
                continue;
            }

            col[c] = true;
            diagonal1[d1] = true;
            diagonal2[d2] = true;

            count += backtrack(row + 1, col, diagonal1, diagonal2, n);

            col[c] = false;
            diagonal1[d1] = false;
            diagonal2[d2] = false;
        }

        return count;
    }
}
