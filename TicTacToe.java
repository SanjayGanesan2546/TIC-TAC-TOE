import java.util.Random;

/**
 * Tic-Tac-Toe Game - Use Cases 1 & 2: Display Empty Board and Toss for First Player
 *
 * UC1: Creates and displays an empty 3x3 Tic-Tac-Toe board on the console.
 * The board is represented using a 2D array, with each cell initialized to '-'
 * to indicate an empty position.
 *
 * UC2: Performs a random toss to decide which player starts first and assigns
 * symbols (X and O) to each player. Stores the current player and symbols for
 * further gameplay.
 */
public class TicTacToe {

    /**
     * Main method that executes the use cases:
     * 1. Creates and initializes the board, then prints it
     * 2. Performs random toss to decide first player and assign symbols
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a 2D array to represent the 3x3 Tic-Tac-Toe board
        char[][] board = new char[3][3];

        // Initialize all positions with '-' to indicate empty cells
        // Using nested loops: outer loop for rows, inner loop for columns
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Display the board header
        System.out.println("Tic-Tac-Toe Board:");
        System.out.println(); // Add blank line for readability

        // Print the board in a readable format
        // Using nested loops to iterate through each cell
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Print each cell followed by a space for proper spacing
                System.out.print(board[i][j] + " ");
            }
            // Move to the next line after printing each row
            System.out.println();
        }

        // UC2: Perform random toss to decide first player and assign symbols
        // Using Random class for fair, unpredictable toss simulation
        Random random = new Random();
        int tossResult = random.nextInt(2); // Generates 0 or 1 randomly

        // Game state variables to store player symbols and current player
        char player1Symbol;
        char player2Symbol;
        int currentPlayer;

        // Conditional logic based on toss result
        if (tossResult == 0) {
            // Player 1 starts with X
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = 1;
            System.out.println("\nToss Result: Player 1 starts first!");
            System.out.println("Player 1 symbol: " + player1Symbol);
            System.out.println("Player 2 symbol: " + player2Symbol);
        } else {
            // Player 2 starts with X
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = 2;
            System.out.println("\nToss Result: Player 2 starts first!");
            System.out.println("Player 1 symbol: " + player1Symbol);
            System.out.println("Player 2 symbol: " + player2Symbol);
        }

        // Current player and symbols are now stored for future use cases
        System.out.println("Current player: Player " + currentPlayer);
    }
}