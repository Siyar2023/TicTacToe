import java.util.Scanner;   // Import the Scanner class to read user input from the keyboard
public class Main {

    // ================= GAME BOARD =================
// 3x3 Tic Tac Toe board represented as a 2D array of characters
// ' ' (space) means the cell is empty
// Note: Array indices are 0-2 internally, even if the player enters 1-3
    static char[][] board = {
            {' ', ' ', ' '}, // Row 0 (player sees as row 1)
            {' ', ' ', ' '}, // Row 1 (player sees as row 2)
            {' ', ' ', ' '}  // Row 2 (player sees as row 3)
    };  // Board is empty at the start of the game
    public static void main(String[] args) {
        // Scanner for reading input from the console
        Scanner scanner = new Scanner(System.in);

        // Show player legend
        System.out.println("X:Player  O:CPU");

        // Main game loop
        while (true) {
            printBoard();        // Display the current board
            playerMove(scanner); // Player's turn

            // Check if player has won
            if (checkWin('X')) {
                printBoard();
                System.out.println("You won!");
                break;
            }

            // Check for a draw
            if (isFull()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            aiMove(); // AI's turn

            // Check if AI has won
            if (checkWin('O')) {
                printBoard();
                System.out.println("Computer won!");
                break;
            }
        }

        scanner.close(); // Close the scanner (good practice)
    }

    // ================= PRINT BOARD =================
    static void printBoard() {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.println("| " + board[i][0] + " " + board[i][1] + " " + board[i][2] + " |");
        }
        System.out.println("---------");
    }

    // ================= PLAYER MOVE =================
    // Reads player's input (1-3) and places 'X'
    static void playerMove(Scanner scanner) {
        int row, col;

        while (true) {
            System.out.print("Row (1-3): ");    // Ask for row 1-3
            row = scanner.nextInt() - 1;        // Convert to 0-2 index
            System.out.print("Column (1-3): "); // Ask for column 1-3
            col = scanner.nextInt() - 1;        // Convert to 0-2 index

            // Validate input: inside board and empty
            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                board[row][col] = 'X'; // Place player's mark
                break;
            } else {
                System.out.println("Invalid or occupied! Try again.");
            }
        }
    }

    // ================= AI MOVE =================
    // AI logic: win, block, take center, corners, or first empty cell
    static void aiMove() {
        // Try to win
        if (tryWinOrBlock('O')) return;

        // Block the player
        if (tryWinOrBlock('X')) return;

        // Take center if available
        if (board[1][1] == ' ') {
            board[1][1] = 'O';
            return;
        }

        // Take a corner if available
        int[][] corners = {{0,0},{0,2},{2,0},{2,2}};
        for (int[] c : corners) {
            if (board[c[0]][c[1]] == ' ') {
                board[c[0]][c[1]] = 'O';
                return;
            }
        }

        // Take first empty cell otherwise
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = 'O';
                    return;
                }
            }
        }
    }

    // ================= TRY TO WIN OR BLOCK =================
    // Checks if 'player' can win next move. AI uses to win or block player.
    static boolean tryWinOrBlock(char player) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = player;          // Tentative move
                    if (checkWin(player)) {        // Check if it results in a win
                        if (player == 'X') board[i][j] = 'O'; // Block player
                        return true;               // Move made
                    }
                    board[i][j] = ' ';             // Reset if not winning
                }
            }
        }
        return false; // No winning/blocking move
    }

    // ================= CHECK WIN =================
    // Returns true if specified player has three in a row
    static boolean checkWin(char player) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true; // Row win
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true; // Column win
        }

        // Check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false; // No win
    }

    // ================= CHECK DRAW =================
    // Returns true if board is full (draw)
    static boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') // Empty cell exists
                    return false;
            }
        }
        return true; // Board full
    }
}