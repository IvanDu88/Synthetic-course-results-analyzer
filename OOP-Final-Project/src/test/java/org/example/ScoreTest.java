package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 * This class test the Score class to ensure it works as expected
 */
public class ScoreTest {

    @Test
    void constructorFailTest() {
        assertThrows(IllegalArgumentException.class, ()-> new Score(-1, 0, false));
        assertThrows(IllegalArgumentException.class, ()-> new Score(-0.001, 0, false));
        assertThrows(IllegalArgumentException.class, ()-> new Score(101, 0, false));
        assertThrows(IllegalArgumentException.class, ()-> new Score(100.01, 0, false));
        assertThrows(IllegalArgumentException.class, ()-> new Score(50, -1, false));
        assertThrows(IllegalArgumentException.class, ()-> new Score(50, 5, true));
    }

    @Test
    void constructorSuccessTest() {
        assertDoesNotThrow(()-> new Score(0, 0, false));
        assertDoesNotThrow(()-> new Score(100, 0, false));
        assertDoesNotThrow(()-> new Score(0, 5, false));
        assertDoesNotThrow(()-> new Score(39.41231213, 0, true));
        assertDoesNotThrow(()-> new Score(50.3, 0, true));
    }

    @Test
    void validReturnTest() {
        Score s = new Score(100, 0, false);
        Score s2 = new Score(34.532, 0, true);
        assertEquals(100, s.getGrade());
        assertEquals(0, s.getDaysLate());
        assertFalse(s.isMissing());
        assertEquals(34.532, s2.getGrade());
        assertEquals(0, s2.getDaysLate());
        assertTrue(s2.isMissing());
    }

}
