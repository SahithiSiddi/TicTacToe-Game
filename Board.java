import java.util.Arrays;

// Class representing the Tic Tac Toe board
public class Board {
    private char[][] board; // 2D array representing the 3x3 game board
    private final int SIZE = 3; // Size of the board (3x3)

    // Constructor: initializes the board with empty spaces
    public Board() {
        board = new char[SIZE][SIZE]; // Create a 3x3 board
        for (char[] row : board) {
            Arrays.fill(row, ' '); // Fill each cell with a space character to indicate empty
        }
    }

    // Method to display the current state of the board
    public void printBoard() {
        System.out.println("-------------"); // Top border
        for (int i = 0; i < SIZE; i++) { // Loop through rows
            System.out.print("| ");
            for (int j = 0; j < SIZE; j++) { // Loop through columns
                System.out.print(board[i][j] + " | "); // Print each cell with borders
            }
            System.out.println(); // Move to next line after row
            System.out.println("-------------"); // Row separator
        }
    }

    // Method to place a player's symbol (X or O) on the board
    public boolean placeMark(int row, int col, char symbol) {
        // Check if the position is valid and empty
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE && board[row][col] == ' ') {
            board[row][col] = symbol; // Place the symbol
            return true; // Move was successful
        }
        return false; // Move was invalid
    }

    // Method to check if a player has won
    public boolean checkWin(char symbol) {
        // Check all rows and columns for a win
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) || // Row check
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) { // Column check
                return true; // Player has won
            }
        }
        // Check both diagonals for a win
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) || // Top-left to bottom-right
            (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) { // Top-right to bottom-left
            return true; // Player has won
        }

        return false; // No win found
    }

    // Method to check if the board is completely filled (draw)
    public boolean isFull() {
        for (int i = 0; i < SIZE; i++) { // Loop through rows
            for (int j = 0; j < SIZE; j++) { // Loop through columns
                if (board[i][j] == ' ') { // If any cell is empty
                    return false; // Board is not full
                }
            }
        }
        return true; // Board is full
    }
}
