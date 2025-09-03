package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class WordleGameMain {
    private static final int WORD_LENGTH = 5;
    private static final int MAX_ATTEMPTS = 5;

   
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_RESET = "\u001B[0m";

    public static void main(String[] args) throws IOException {

        List<String> wordList = Files.readAllLines(Paths.get("src/main/resources/wordlist.txt"));
        Random random = new Random();
        String randomWord = wordList.get(random.nextInt(wordList.size())).toLowerCase();
        System.out.println("Random word is: " +randomWord);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Wordle Game started");
        System.out.println("Guess the 5-letter word. You have " + MAX_ATTEMPTS + " attempts.");
        System.out.println("In response : G = correct, Y = correct letter wrong position, _ = wrong");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Attempt " + attempt + ": ");
            String guess = scanner.nextLine().trim().toLowerCase();

            if (guess.length() != WORD_LENGTH) {
                System.out.println("Guess must be 5 letters.");
                attempt--;
                continue;
            }

            String feedback = generateFeedback(randomWord, guess);
            System.out.println(feedback);

            if (guess.equals(randomWord)) {
                System.out.println("You guessed the word.");
                return;
            }
        }

        System.out.println("Out of attempts! The word was: " + randomWord);
    }

    public static String generateFeedback(String randomWord, String guess) {
        char[] feedback = new char[WORD_LENGTH];
        boolean[] randomWordUsed = new boolean[WORD_LENGTH];
        StringBuilder output = new StringBuilder();


        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == randomWord.charAt(i)) {
                feedback[i] = 'G';
                randomWordUsed[i] = true;
            }
        }


        for (int i = 0; i < WORD_LENGTH; i++) {
            if (feedback[i] != 'G') {
                boolean found = false;
                for (int j = 0; j < WORD_LENGTH; j++) {
                    if (!randomWordUsed[j] && guess.charAt(i) == randomWord.charAt(j)) {
                        feedback[i] = 'Y';
                        randomWordUsed[j] = true;
                        found = true;
                        break;
                    }
                }
                if (!found) feedback[i] = '_';
            }
        }


        for (int i = 0; i < WORD_LENGTH; i++) {
            char ch = guess.charAt(i);
            if (feedback[i] == 'G') {
                output.append(ANSI_GREEN).append(ch).append(ANSI_RESET);
            } else if (feedback[i] == 'Y') {
                output.append(ANSI_YELLOW).append(ch).append(ANSI_RESET);
            } else {
                output.append(ch);
            }
        }

        return output.toString();
    }
}