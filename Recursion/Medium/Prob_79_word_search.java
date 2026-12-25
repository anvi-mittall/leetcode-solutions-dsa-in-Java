package Recursion.Medium;

public class Prob_79_word_search {
    public boolean exist(char[][] board, String word) {
        for(int r=0; r<board.length; r++){
            for(int c=0; c<board[0].length; c++){
                if(allPath(board, word, r, c, 0)){
                    return true;
                }
            }
        }
        return false;
    }

    static boolean allPath(char[][] board, String word, int r, int c, int index){
        if(index == word.length()){
            return true;
        }

        if(r<0 || c<0 || r >= board.length || c >= board[0].length){
            return false;
        }

        if(board[r][c] == '#' || board[r][c] != word.charAt(index)){
            return false;
        }

        // Mark the cell as visited
        char ch = board[r][c];
        board[r][c] = '#';

        boolean down = false;
        if(r < board.length){
            down = allPath(board, word, r+1, c, index + 1);
        }

        boolean right = false;
        if(c < board[0].length){
            right = allPath(board, word, r, c+1, index + 1);
        }

        boolean up = false;
        if(r > 0){
            up = allPath(board, word, r-1, c, index + 1);
        }

        boolean left = false;
        if(c > 0){
            left = allPath(board, word, r, c-1, index + 1);
        }

        // Restore the cell's original value
        board[r][c] = ch;

        return down || right || up || left;
    }

    public static void main(String[] args) {
        Prob_79_word_search solution = new Prob_79_word_search();
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word = "ABCCED"; // Example input word
        boolean result = solution.exist(board, word);
        
        System.out.println("Does the word \"" + word + "\" exist in the board? " + result);
    }
}
