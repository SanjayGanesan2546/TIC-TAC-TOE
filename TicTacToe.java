import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        // -------- UC1: Create and display board --------
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("Empty Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        // -------- UC2: Toss --------
        Random random = new Random();
        int toss = random.nextInt(2);

        String currentPlayer;
        char player1Symbol, player2Symbol;

        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = "Player 2";
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        System.out.println("\nToss Result:");
        System.out.println(currentPlayer + " starts first!");
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }
}