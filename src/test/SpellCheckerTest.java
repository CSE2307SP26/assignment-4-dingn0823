package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import main.SpellChecker;

public class SpellCheckerTest {

    // 1) how many words
    @Test
    public void testWordCount() {
        SpellChecker spellChecker = new SpellChecker();

        int words = spellChecker.getNumberOfWords();

        assertEquals(0, words);
    }
    
    // 2) when a new word is added
    @Test
    public void testWordCountGoesUpByOneWhenNewWordAdded() {
        SpellChecker spellChecker = new SpellChecker();

        int before = spellChecker.getNumberOfWords();
        spellChecker.addWord("cat");
        int after = spellChecker.getNumberOfWords();

        assertEquals(before + 1, after);
    }

    // 3) adding a word already contained does not change count
    @Test
    public void testAddDuplicateDoesNotChangeCount() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        int before = spellChecker.getNumberOfWords();
        spellChecker.addWord("cat");
        int after = spellChecker.getNumberOfWords();
        
        assertEquals(before, after);
    }

    // 4) accept a properly spelled word and returns indication properly spelled
    @Test
    public void testProperlySpelledWordReturnsTrue() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        boolean result = spellChecker.isCorrect("cat");

        assertTrue(result);
    }

    // 5) accept a improperly spelled word and returns indication improperly spelled
    @Test
    public void testImproperlySpelledWordReturnsFalse() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        boolean result = spellChecker.isCorrect("dog");

        assertFalse(result);
    }

    // 6) ignore when checking spelling
    @Test
    public void testIgnoreWhenCheckingSpelling() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        boolean result = spellChecker.isCorrect("CaT");

        assertTrue(result);
    }

    // 7) suggest alphabetically closest word for any string
    @Test
    public void testClosestWord() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("bank");
        spellChecker.addWord("benk");
        String suggestion = spellChecker.suggestWord("bamk");

        assertEquals("bank", suggestion);
    }

    // 8) if properly spelled, suggest returns the original word
    @Test
    public void testReturnsOriginalWordIfAlreadyCorrect() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        String word = spellChecker.suggestWord("CaT");

        assertEquals("CaT", word);
    }

    // 9) extra: adding same word different case should not change count
    @Test
    public void testAddDuplicateDifferentCaseDoesNotChangeCount() {
        SpellChecker spellChecker = new SpellChecker();

        spellChecker.addWord("cat");
        int before = spellChecker.getNumberOfWords();
        spellChecker.addWord("CaT");
        int after = spellChecker.getNumberOfWords();

        assertEquals(before, after);
    }

    // 10) extra: suggest returns null when spellchecker has no words
    @Test
    public void testReturnsNullWhenEmpty() {
        SpellChecker spellChecker = new SpellChecker();
        String word = spellChecker.suggestWord("bamk");

        assertNull(word);
    }
}