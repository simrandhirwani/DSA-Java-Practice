public class nQueens {
    //time complexity -->O(n!)

    // public static boolean issafe(char board[][],int row,int col){
    //     //vertical up
    //     for(int i = row-1;i>=0;i--){
    //         if(board[i][col]== 'Q'){
    //             return false;
    //         }
    //     }
    //     //diag left up
    //     for(int i =  row-1,j = col-1;i>0 && j>0;i--,j--){
    //         if(board[i][j]=='Q'){
    //         return false;
    //         }
    //     }
    //     //diag right up
    //     for(int i = row-1,j=col+1;i>=0 && j<board.length;i--,j++){
    //          if(board[i][j]=='Q'){
    //         return false;
    //         }
    //     }
    //     return true;
    // }

    // public static void nQueen(char board[][],int row){
    //     System.out.println("----------------------------------");
    //     for(int j = 0;j<board.length;j++){
    //         if(issafe(board,row,j)){
    //         board[row][j] = 'Q';
    //         nQueen(board,row+1); // function call
    //         board[row][j] = '.'; //backtrackingstep
    //         }
    //     }
    // }

    // public static void printBoard(char board[][]){
    //     for(int i = 0;i<board.length;i++){
    //         for(int j = 0;j<board.length;j++){
    //             System.out.println(board[i][j]+ " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void main(String[] args) {
    //     int n = 4;
    //     char board[][]= new char [n][n];

    //     //initialize
    //     for(int i = 0;i<n;i++){
    //         for(int j = 0;j<n;j++){
    //             board[i][j] = 'x';
    //         }
    //     }
    //     nQueen(board,0);
    // }


    public static boolean isSafe(char[][] board, int row, int col) {
        // vertical up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') return false;
        }

        // diag left-up
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // diag right-up
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    public static void nQueen(char[][] board, int row) {
        if (row == board.length) {
            printBoard(board);
            System.out.println("----------------------------------");
            return;
        }

        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';       // Place queen
                nQueen(board, row + 1);    // Recurse
                board[row][j] = '.';       // Backtrack
            }
        }
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];

        // initialize board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        nQueen(board, 0);
    }
}


