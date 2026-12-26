package Recursion.Hard;

import java.util.ArrayList;
import java.util.List;

public class Prob_51_N_queens {
    List<List<String>> ans = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        boolean[][] board = new boolean[n][n];
        queens(board,0);
        return ans;
    }

    int queens(boolean[][] board, int row){
        if(row == board.length){
            ans.add(display(board));
            return 1;
        }

        int count = 0;
        for(int col=0; col<board.length; col++){
            if(isSafe(board, row, col)){
                board[row][col] = true;
                count += queens(board, row+1);
                board[row][col] = false;
            }
        }
        return count;
    }

    private static boolean isSafe(boolean[][] board, int row, int col){
        for(int i=0; i<row; i++){
            if(board[i][col]){
                return false;
            }
        }

        int maxLeft = Math.min(row, col);
        for(int i=0; i<= maxLeft; i++){
            if(board[row-i][col-i]){
                return false;
            }
        }

        int maxRight = Math.min(row, board.length - col -1);
        for(int i=0; i<= maxRight; i++){
            if(board[row-i][col + i]){
                return false;
            }
        }
        return true;
    }

    private List<String> display(boolean[][] board){
        List<String> result = new ArrayList<>();
        for(boolean[] row : board){
            StringBuilder s = new StringBuilder();
            for(boolean element : row){
                if(element){
                    s.append("Q");
                }else{
                    s.append(".");
                }
            }
            result.add(s.toString());
        }
        return result;
    }

    public static void main(String[] args) {
        Prob_51_N_queens solution = new Prob_51_N_queens();
        int n = 4;
        List<List<String>> solutions = solution.solveNQueens(n);
        for (List<String> sol : solutions) {
            for (String row : sol) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
