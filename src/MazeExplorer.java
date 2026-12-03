import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] maze = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1, 0, 1},
            {1, 0, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 1, 2, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;
        boolean won = false;
        boolean quit = false;

        System.out.println("=== MAZE EXPLORER ===");
        System.out.println("# wall, . path, E exit, P you");
        System.out.println("Type up, down, left, right or exit");

        while (!won && !quit) {
            System.out.println();
            printMaze(maze, playerRow, playerCol);
            System.out.println("Moves: " + moves);
            System.out.print("Move: ");
            String command = sc.nextLine().trim().toLowerCase();

            int newRow = playerRow;
            int newCol = playerCol;

            if (command.equals("up")) {
                newRow--;
            } else if (command.equals("down")) {
                newRow++;
            } else if (command.equals("left")) {
                newCol--;
            } else if (command.equals("right")) {
                newCol++;
            } else if (command.equals("exit")) {
                quit = true;
                continue;
            } else {
                System.out.println("Wrong command");
                continue;
            }

            if (newRow < 0 || newRow >= maze.length || newCol < 0 || newCol >= maze[newRow].length) {
                System.out.println("You can't go there");
            } else if (maze[newRow][newCol] == 1) {
                System.out.println("Wall!");
            } else {
                playerRow = newRow;
                playerCol = newCol;
                moves++;
                System.out.println("You moved " + command);
                if (maze[playerRow][playerCol] == 2) {
                    won = true;
                }
            }
        }

        System.out.println();
        if (won) {
            printMaze(maze, playerRow, playerCol);
            System.out.println("You found the exit!");
        } else {
            System.out.println("Game over");
        }
        System.out.println("Moves: " + moves);
    }

    public static void printMaze(int[][] maze, int playerRow, int playerCol) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == playerRow && j == playerCol) {
                    System.out.print("P ");
                } else if (maze[i][j] == 1) {
                    System.out.print("# ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
