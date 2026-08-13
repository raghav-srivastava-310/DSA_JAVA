package Backtracking;

public class NQueens {
    public static void main(String[] args) {
        int n=4;
        int[][] board = new int[n][n];
        nQueens(board,0);
    }
    public static void nQueens(int[][] board,int row){
        if(row==board.length){
            printBoard(board);
            System.out.println();
            return;
        }
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board,row,col)){
                board[row][col]=1;
                nQueens(board,row+1);
                board[row][col]=0;
            }

        }
    }
    public static boolean isSafe(int[][] board, int row ,int col){
        for (int i = 0; i < row; i++) {
            if (board[i][col]==1){
                return false;
            }
        }
        int r =row;
        int c =col;
        while(r>=0&&c>=0){
            if (board[r][c]==1)
                return false;
            r--;
            c--;
        }
        r=row;
        c=col;
        while(r>=0&&c<board.length){
            if (board[r][c]==1) return false;
            r--;
            c++;
        }
        return true;
    }

    public static void printBoard(int[][] board){
        for (int[] row :board){
            for (int value :row){
                System.out.println(value + "");
            }
            System.out.println();
        }
    }

}
