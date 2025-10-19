import java.util.Scanner;

public class Game {
    // Instance of the board class representing the game board
    private Board board;
    
    // Two player objects representing player1 and player2
    private Player player1;
    private Player player2;
    
    // Keeps track of whose turn it is currently
    private Player currentPlayer;
    
    // Scanner object to read input from the user
    private Scanner scanner;

    // Constructor for the game class
    public Game() {
        // Initialize the game board
        board = new Board();
        
        // Initialize Scanner for user input
        scanner = new Scanner(System.in);

        // Ask for Player 1's name
        System.out.print("Enter Player 1 name: ");
        String p1 = scanner.nextLine();
        
        // Ask for Player 2's name
        System.out.print("Enter Player 2 name: ");
        String p2 = scanner.nextLine();

        // Create player objects with their respective symbols ('X' and 'O')
        player1 = new Player(p1, 'X');
        player2 = new Player(p2, 'O');
        
        // Set the current player to Player 1 initially
        currentPlayer = player1;
    }

    // Starts the game
    public void start() {
        System.out.println("\n=== Welcome to Tic Tac Toe ===");
        
        // Print the empty board before starting the game
        board.printBoard();

        // Main game loop
        while (true) {
            // Show whose turn it is and their symbol
            System.out.println("\n" + currentPlayer.getName() + "'s turn (" + currentPlayer.getSymbol() + ")");
            int row, col;

            // Loop to get a valid move from the current player
            while (true) {
                // Ask player for row and column input
                System.out.print("Enter row (0, 1, or 2): ");
                row = scanner.nextInt();
                System.out.print("Enter column (0, 1, or 2): ");
                col = scanner.nextInt();

                // Try placing the symbol; if successful, exit loop, else ask again
                if (board.placeMark(row, col, currentPlayer.getSymbol())) {
                    break;
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            }

            // Print the updated board after a move
            board.printBoard();

            // Check if the current player has won
            if (board.checkWin(currentPlayer.getSymbol())) {
                System.out.println("\n " + currentPlayer.getName() + " wins!");
                break;
            }

            // Check if the board is full (draw)
            if (board.isFull()) {
                System.out.println("\nIt's a draw!");
                break;
            }

            // Switch to the other player for the next turn
            switchPlayer();
        }

        // End of game message
        System.out.println("\nGame Over!");
    }

    // Switches the current player to the other player
    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
}
