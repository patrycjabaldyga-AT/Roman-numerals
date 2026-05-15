import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RomanNumeralsTest {

    /* Setting up a private Hashmap for tests */
    private HashMap<Integer, String> testMap;

    /* We set up the map once before every test */
    @BeforeEach
    void setUp() {

        testMap = new HashMap<>();
        testMap.put(1, "I");
        testMap.put(2, "II");
        testMap.put(3, "III");
        testMap.put(4, "IV");
        testMap.put(5, "V");
        testMap.put(6, "VI");
        testMap.put(7, "VII");
        testMap.put(8, "VIII");
        testMap.put(9, "IX");
        testMap.put(10, "X");

    }

    /* Testing a simple direct lookup from the map */
    @Test
    void testSingleDigitLookup() {
        assertEquals("V", RomanNumerals.getRomanNumerals(testMap, 5));
    }

    /*  Testing the logic that combines 'X' + 'II' for 12 */
    @Test
    void testConcatenationLogic() {
        assertEquals("XII", RomanNumerals.getRomanNumerals(testMap, 12));
    }

    /* Testing the exact upper limit 20 */
    @Test
    void testBoundaryValueTwenty() {
        assertEquals("XX", RomanNumerals.getRomanNumerals(testMap, 20));
    }

    /* Checking if the code correctly throws an error for above 20 > example 21 */
    @Test
    void testExceptionForTooHighNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            RomanNumerals.getRomanNumerals(testMap, 21);
        });
    }
}