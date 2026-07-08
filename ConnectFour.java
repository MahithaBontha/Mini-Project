import java.util.Scanner;

public class ConnectFour {

    static final int ROWS = 6;
    static final int COLS = 7;
    static char[][] board = new char[ROWS][COLS];

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char playAgain;

        do {
            initializeBoard();

            char currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) {

                displayBoard();

                System.out.print("Player " + currentPlayer + ", enter column (1-7): ");
                int column = sc.nextInt() - 1;

                if (column < 0 || column >= COLS) {
                    System.out.println("Invalid column! Try again.");
                    continue;
                }

                int row = dropPiece(column, currentPlayer);

                if (row == -1) {
                    System.out.println("Column is full! Choose another.");
                    continue;
                }

                if (checkWin(row, column, currentPlayer)) {
                    displayBoard();
                    System.out.println("Player " + currentPlayer + " Wins!");
                    gameOver = true;
                } else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("It's a Draw!");
                    gameOver = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play Again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        sc.close();
    }

    static void initializeBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = '.';
            }
        }
    }

    static void displayBoard() {

        System.out.println();

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("1 2 3 4 5 6 7");
    }

    static int dropPiece(int column, char player) {

        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][column] == '.') {
                board[i][column] = player;
                return i;
            }
        }

        return -1;
    }

    static boolean isBoardFull() {

        for (int j = 0; j < COLS; j++) {
            if (board[0][j] == '.')
                return false;
        }

        return true;
    }

    static boolean checkWin(int row, int col, char player) {

        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }

    static boolean checkDirection(int row, int col, char player, int dr, int dc) {

        int count = 1;

        int r = row + dr;
        int c = col + dc;

        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c] == player) {
            count++;
            r += dr;
            c += dc;
        }

        r = row - dr;
        c = col - dc;

        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c] == player) {
            count++;
            r -= dr;
            c -= dc;
        }

        return count >= 4;
    }
}