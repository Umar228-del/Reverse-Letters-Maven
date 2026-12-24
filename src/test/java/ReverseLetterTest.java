import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReverseLetterTest {

    @Test
    void testReverseLetters() {

        String result = Main.reverseLetters("J@va the be$t!123");

        assertEquals("t@eb eht av$J!123", result);
    }
    @Test
    void testEmptyString() {

        String result = Main.reverseLetters("");

        assertEquals("", result);
    }
    @Test
    void testCheckingOneLetter() {

        String result = Main.reverseLetters("a");

        assertEquals("a", result);
    }
    @Test
    void testNonletterCharactersDoNotChange() {

        String result = Main.reverseLetters("123 !@#");

        assertEquals("123 !@#", result);
    }
    @Test
    void testAStandardTurn() {

        String result = Main.reverseLetters("abcd");

        assertEquals("dcba", result);
    }
    @Test
    void testNonLettersKeepPositions() {

        String result = Main.reverseLetters("J@va!");

        assertEquals("a@vJ!", result);
    }
    @Test
    void testCaseCheck() {

        String result = Main.reverseLetters("JavA");

        assertEquals("AvaJ", result);
    }
    @Test
    void testNullInput() {

        assertThrows(NullPointerException.class,
                () -> Main.reverseLetters(null));
    }

}
