import org.example.WordleGameMain;
import org.junit.Test;

import static org.junit.Assert.*;

public class WordleGameMainTest {

        @Test
        public void testSomeCorrectPosition() {
            String randomWord = "apple";
            String guess = "apric";
            String feedback = WordleGameMain.generateFeedback(randomWord, guess);
            assertTrue(feedback.startsWith("\u001B[32ma\u001B[0m\u001B[32mp\u001B[0m"));
        }

        @Test
        public void testCorrectLetterWrongPosition() {
            String randomWord = "apple";
            String guess = "peach";
            String feedback = WordleGameMain.generateFeedback(randomWord, guess);
            assertTrue(feedback.contains("\u001B[33mp\u001B[0m"));
        }

        @Test
        public void testNoMatch() {
            String randomWord = "apple";
            String guess = "grind";
            String feedback = WordleGameMain.generateFeedback(randomWord, guess);
            for (char c : guess.toCharArray()) {
                assertFalse(feedback.contains("\u001B[32m" + c));
                assertFalse(feedback.contains("\u001B[33m" + c));
            }
        }

    }

