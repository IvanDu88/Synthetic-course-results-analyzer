package org.example;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains test for GradeBook and also tests for LearnerRecord and StandardCalculationPolicy because GradeBook uses them.
 */
public class GradeBookTest {

    @Test
    void gradeBookConstructorTest() {
        assertThrows(NullPointerException.class, ()->new GradeBook(null));
        assertDoesNotThrow(()-> new GradeBook(new StandardCalculationPolicy()));
    }

    @Test
    void learnerRecordConstructorTest() {
        assertThrows(NullPointerException.class, ()-> new LearnerRecord(null, "123"));
        assertThrows(NullPointerException.class, ()-> new LearnerRecord("TCA", null));
        assertThrows(NullPointerException.class, ()-> new LearnerRecord(null, null));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("", "123"));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("TCA", ""));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("", ""));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("     ", ""));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("", "      "));
        assertThrows(IllegalArgumentException.class, ()-> new LearnerRecord("    ", "      "));
    }

    @Test
    void gradeBookAndLearnerRecordAndAssessmentsMethodsTest() {
        //--OBJECT CREATION--
        GradeBook gradeBook = new GradeBook(new StandardCalculationPolicy());
        LearnerRecord l1 = new LearnerRecord("John", "ABC");
        LearnerRecord l2 = new LearnerRecord("Jack", "DEF");
        LearnerRecord l3 = new LearnerRecord("Ron", "GHI");

        //--ADDING AND SNAPSHOTS TESTS--
        //Throws on null add
        assertThrows(NullPointerException.class, ()-> gradeBook.addLearner(null));
        //Successful adds
        assertTrue(gradeBook.addLearner(l1));
        assertTrue(gradeBook.addLearner(l2));
        assertTrue(gradeBook.addLearner(l3));
        //Check if each one is in the grade book
        List<LearnerRecord> learners = gradeBook.getLearners();
        assertTrue(learners.contains(l1));
        assertTrue(learners.contains(l2));
        assertTrue(learners.contains(l3));
        //Dupe doesn't work
        assertFalse(gradeBook.addLearner(l1));
        assertFalse(gradeBook.addLearner(new LearnerRecord("Jeffery", "ABC")));
        //Make sure the original snapshot didn't get modified and a new one didn't either on a failed add
        assertTrue(learners.contains(l1));
        assertTrue(learners.contains(l2));
        assertTrue(learners.contains(l3));
        List<LearnerRecord> learners2 = gradeBook.getLearners();
        assertTrue(learners2.contains(l1));
        assertTrue(learners2.contains(l2));
        assertTrue(learners2.contains(l3));

        //--REMOVAL TESTS--
        //Make sure removing null or blank throws
        assertThrows(NullPointerException.class, ()-> gradeBook.removeLearner(null));
        assertThrows(IllegalArgumentException.class, ()-> gradeBook.removeLearner(""));
        assertThrows(IllegalArgumentException.class, ()-> gradeBook.removeLearner("   "));
        //Make sure removing a non-existent ID doesn't work
        assertFalse(gradeBook.removeLearner("HIL"));
        //Make sure the original snapshot didn't get modified and a new one didn't either on a failed remove
        assertTrue(learners.contains(l1));
        assertTrue(learners.contains(l2));
        assertTrue(learners.contains(l3));
        List<LearnerRecord> learners3 = gradeBook.getLearners();
        assertTrue(learners3.contains(l1));
        assertTrue(learners3.contains(l2));
        assertTrue(learners3.contains(l3));
        //Successful removal test
        assertTrue(gradeBook.removeLearner("ABC"));
        //Make sure previous snapshot size is the same still and gradebook version is size 2 now
        assertEquals(3, learners3.size());
        assertEquals(2, gradeBook.getLearners().size());
    }
}
