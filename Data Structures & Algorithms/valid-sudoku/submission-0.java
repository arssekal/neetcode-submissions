class Solution {
    public boolean isValidSudoku(char[][] board) {

        // rows + columns
        for (int i = 0; i < 9; i++) {

            Set<Character> rowSet = new HashSet<>();
            Set<Character> colSet = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                // row
                if (board[i][j] != '.') {
                    if (!rowSet.add(board[i][j])) return false;
                }

                // column
                if (board[j][i] != '.') {
                    if (!colSet.add(board[j][i])) return false;
                }
            }
        }

        // 3x3 sub-boxes
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {

                Set<Character> set = new HashSet<>();

                for (int i = boxRow * 3; i < boxRow * 3 + 3; i++) {
                    for (int j = boxCol * 3; j < boxCol * 3 + 3; j++) {

                        if (board[i][j] != '.') {
                            if (!set.add(board[i][j])) return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}