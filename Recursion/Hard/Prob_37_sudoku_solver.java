package Recursion.Hard;

public class Prob_37_sudoku_solver {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public boolean solve(char[][] board) {

        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {

                if(board[row][col] == '.') {

                    for(char num = '1'; num <= '9'; num++) {

                        if(isValid(board, row, col, num)) {

                            board[row][col] = num;

                            if(solve(board)) {
                                return true;
                            }

                            // Backtracking
                            board[row][col] = '.';
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    public boolean isValid(char[][] board, int row,
                           int col, char num) {

        // Check row and column
        for(int i = 0; i < 9; i++) {

            if(board[row][i] == num) {
                return false;
            }

            if(board[i][col] == num) {
                return false;
            }
        }

        // Find starting position of 3x3 box
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        // Check 3x3 box
        for(int r = startRow; r < startRow + 3; r++) {
            for(int c = startCol; c < startCol + 3; c++) {

                if(board[r][c] == num) {
                    return false;
                }
            }
        }

        return true;
    }
}
