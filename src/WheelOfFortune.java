import java.util.Random;
import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] words = {"JAVA", "ARRAY", "STRING", "METHOD", "SCANNER", "MATRIX", "LOOP"};
        String word = words[random.nextInt(words.length)];

        boolean[] revealed = new boolean[word.length()];
        String usedLetters = "";
        int attempts = 6;
        int score = 0;

        System.out.println("=== WHEEL OF FORTUNE ===");
        System.out.println("Guess the word. You have 6 attempts.");

        while (attempts > 0 && !isSolved(revealed)) {
            System.out.println();
            printWord(word, revealed);
            System.out.println("Score: " + score + "  Attempts: " + attempts + "  Used: " + usedLetters);
            System.out.print("Enter a letter: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Enter one letter!");
                continue;
            }

            char letter = input.charAt(0);
            if (usedLetters.contains(input)) {
                System.out.println("You already tried this letter");
                continue;
            }
            usedLetters = usedLetters + letter + " ";

            int opened = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter && !revealed[i]) {
                    revealed[i] = true;
                    opened++;
                }
            }

            if (opened > 0) {
                score = score + opened * 10;
                System.out.println("Correct! +" + (opened * 10));
            } else {
                attempts--;
                System.out.println("Wrong letter");
            }
        }

        System.out.println();
        if (isSolved(revealed)) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        System.out.println("The word was " + word);
        System.out.println("Score: " + score);
    }

    public static void printWord(String word, boolean[] revealed) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    public static boolean isSolved(boolean[] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }
}
