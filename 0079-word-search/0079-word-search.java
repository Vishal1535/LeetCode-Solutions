
class Solution {

    public boolean exist(char[][] board, String word) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {

                if (board[i][j] == word.charAt(0)) {

                    if (Helper(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean Helper(char[][] board, String word,
                          int i, int j, int idx) {

        // Base Case: pura word mil gaya
        if (idx == word.length()) {
            return true;
        }

        // Boundary check
        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return false;
        }

        // Character match nahi hua
        if (board[i][j] != word.charAt(idx)) {
            return false;
        }

        // Current cell ko visited mark karo
        char temp = board[i][j];
        board[i][j] = '#';

        // 4 directions
        boolean up = Helper(board, word, i - 1, j, idx + 1);

        boolean down = Helper(board, word, i + 1, j, idx + 1);

        boolean left = Helper(board, word, i, j - 1, idx + 1);

        boolean right = Helper(board, word, i, j + 1, idx + 1);

        // Backtracking: original character restore karo
        board[i][j] = temp;

        return up || down || left || right;
    }
}
