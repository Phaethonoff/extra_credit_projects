import java.util.Random;
import java.util.Scanner;

public class Battleship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];
        fillWater(playerBoard);
        fillWater(computerBoard);

        System.out.println("=== BATTLESHIP ===");
        System.out.println("~ water, S ship, X hit, o miss");
        System.out.println();

        placePlayerShips(playerBoard, sc);
        placeComputerShips(computerBoard, random);

        int playerShipsLeft = 3;
        int computerShipsLeft = 3;
        int playerShots = 0;
        int computerShots = 0;

        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            System.out.println();
            System.out.println("Your board:");
            printBoard(playerBoard);
            System.out.println("Computer board:");
            printEnemyBoard(computerBoard);
            System.out.println("Your ships: " + playerShipsLeft + "  Computer ships: " + computerShipsLeft);

            System.out.print("Shoot row (0-9): ");
            int row = readNumber(sc);
            System.out.print("Shoot column (0-9): ");
            int col = readNumber(sc);

            if (row < 0 || row > 9 || col < 0 || col > 9) {
                System.out.println("Wrong coordinates, try again");
                continue;
            }
            if (computerBoard[row][col] == 'X' || computerBoard[row][col] == 'o') {
                System.out.println("You already shot here, try again");
                continue;
            }

            playerShots++;
            if (computerBoard[row][col] == 'S') {
                computerBoard[row][col] = 'X';
                computerShipsLeft--;
                System.out.println("Hit!");
            } else {
                computerBoard[row][col] = 'o';
                System.out.println("Miss");
            }

            if (computerShipsLeft == 0) {
                break;
            }

            int r = random.nextInt(10);
            int c = random.nextInt(10);
            while (playerBoard[r][c] == 'X' || playerBoard[r][c] == 'o') {
                r = random.nextInt(10);
                c = random.nextInt(10);
            }

            computerShots++;
            System.out.println("Computer shoots " + r + " " + c);
            if (playerBoard[r][c] == 'S') {
                playerBoard[r][c] = 'X';
                playerShipsLeft--;
                System.out.println("Computer hit your ship!");
            } else {
                playerBoard[r][c] = 'o';
                System.out.println("Computer missed");
            }
        }

        System.out.println();
        System.out.println("Your board:");
        printBoard(playerBoard);
        System.out.println("Computer board:");
        printBoard(computerBoard);

        if (computerShipsLeft == 0) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
        System.out.println("Your shots: " + playerShots);
        System.out.println("Computer shots: " + computerShots);
    }

    public static void fillWater(char[][] board) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                board[i][j] = '~';
            }
        }
    }

    public static void printBoard(char[][] board) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printEnemyBoard(char[][] board) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                if (board[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static int readNumber(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Enter a number!");
            sc.next();
        }
        return sc.nextInt();
    }

    public static void placePlayerShips(char[][] board, Scanner sc) {
        int placed = 0;
        while (placed < 3) {
            System.out.println("Ship " + (placed + 1));
            System.out.print("Row (0-9): ");
            int row = readNumber(sc);
            System.out.print("Column (0-9): ");
            int col = readNumber(sc);

            if (row < 0 || row > 9 || col < 0 || col > 9) {
                System.out.println("Wrong coordinates, try again");
            } else if (board[row][col] == 'S') {
                System.out.println("There is already a ship here");
            } else {
                board[row][col] = 'S';
                placed++;
                printBoard(board);
            }
        }
    }

    public static void placeComputerShips(char[][] board, Random random) {
        int placed = 0;
        while (placed < 3) {
            int row = random.nextInt(10);
            int col = random.nextInt(10);
            if (board[row][col] != 'S') {
                board[row][col] = 'S';
                placed++;
            }
        }
        System.out.println("Computer placed its ships");
    }
}
