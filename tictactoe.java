import java.util.Scanner;
public class tictactoe {
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Tic Tac Toe ===");
        System.out.print("Enter name of Player 1 (X): ");
        String player1 = sc.nextLine();
        System.out.print("Enter name of Player 2 (O): ");
        String player2 = sc.nextLine();
        System.out.println("\nGame started between " + player1 + " and " + player2 + "!\n");

        boolean playAgain;
        do {
            resetBoard();
            playGame(player1, player2);
            System.out.print("\nDo you want to play again? (y/n): ");
            playAgain = sc.next().trim().equalsIgnoreCase("y");
            sc.nextLine(); // clear buffer
        } while (playAgain);

        System.out.println("\nThanks for playing!");
    }

    // Reset the 3x3 board
    static void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    // Main gameplay
    static void playGame(String p1, String p2) {
        char current = 'X';
        String currentPlayer = p1;
        int moves = 0;
        boolean win = false;

        while (moves < 9 && !win) {
            printBoard();
            System.out.println(currentPlayer + "'s turn to play (" + current + ")");
            System.out.print("Enter row and column (e.g. 1 2): ");

            int row, col;
            try {
                row = sc.nextInt();
                col = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter two numbers separated by a space.\n");
                sc.nextLine(); // clear invalid input
                continue;
            }

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Out of bounds! Choose between 0 and 2.\n");
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println("Cell already taken! Try another one.\n");
                continue;
            }

            board[row][col] = current;
            moves++;

            if (checkWinner(current)) {
                printBoard();
                System.out.println("\n🎉 " + currentPlayer + " (" + current + ") wins!");
                win = true;
                break;
            }

            // Switch turns
            if (current == 'X') {
                current = 'O';
                currentPlayer = p2;
            } else {
                current = 'X';
                currentPlayer = p1;
            }
        }

        if (!win && moves == 9) {
            printBoard();
            System.out.println("\nIt's a draw!");
        }
    }

    // Display the board neatly like your example
    static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("    0     1     2 ");
        System.out.println("  +-----+-----+-----+");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " |  ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + "  |  ");
            }
            System.out.println();
            System.out.println("  +-----+-----+-----+");
        }
        System.out.println();
    }

    // Check winner logic
    static boolean checkWinner(char p) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                (board[0][i] == p && board[1][i] == p && board[2][i] == p))
                return true;
        }
        if ((board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
            (board[0][2] == p && board[1][1] == p && board[2][0] == p))
            return true;
        return false;
    }
}
