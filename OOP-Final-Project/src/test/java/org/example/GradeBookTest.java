package org.example;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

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
        Assessment a1 = new Assessment("A1", 5.0, "T1", 100.0, "Test");
        Assessment a2 = new Assessment("A2", 10.0, "T2", 100.0, "Test");
        Assessment a3 = new Assessment("A3", 15.0, "AT3", 120.0, "Assessment");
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
        //Check that name and id matches
        assertEquals(l1.getName(), learners.getFirst().getName());
        assertEquals(l1.getId(), learners.getFirst().getId());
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
        //Removing from an empty gradebook
        assertFalse(new GradeBook(new StandardCalculationPolicy()).removeLearner("LEA"));

        //--ADDING ASSESSMENTS TEST--
        assertTrue(gradeBook.addAssessment(a1));
        assertTrue(gradeBook.addAssessment(a2));
        assertTrue(gradeBook.addAssessment(a3));
        // Check that all assessments were added
        assertEquals(3, gradeBook.getAssessments().size());
        // Check that the correct assessments are stored
        assertTrue(gradeBook.getAssessments().contains(a1));
        assertTrue(gradeBook.getAssessments().contains(a2));
        assertTrue(gradeBook.getAssessments().contains(a3));
        // Adding a duplicate assessment should fail
        assertFalse(gradeBook.addAssessment(a1));
        // Adding null should throw an exception
        assertThrows(NullPointerException.class, () -> gradeBook.addAssessment(null));
        // Check that failed additions did not change the assessments
        assertEquals(3, gradeBook.getAssessments().size());

        //--REMOVE ASSESSMENTS TEST--
        assertTrue(gradeBook.removeAssessment("A1"));
        //check size equal 2 now
        assertEquals(2, gradeBook.getAssessments().size());
        //Check that the correct assessments are stored
        assertFalse(gradeBook.getAssessments().contains(a1));
        assertTrue(gradeBook.getAssessments().contains(a2));
        assertTrue(gradeBook.getAssessments().contains(a3));
        //Adding it back should have no problem
        assertTrue(gradeBook.addAssessment(a1));
        //check size equal 3 now
        assertEquals(3, gradeBook.getAssessments().size());

        //--ADD NEW GRADE TEST--
        //Invalid arguments
        assertThrows(NullPointerException.class, () -> gradeBook.addNewGrade(null, "A1", new Score(5, 0, false)));
        assertThrows(NullPointerException.class, () -> gradeBook.addNewGrade("ABC", null, new Score(5, 0, false)));
        assertThrows(NullPointerException.class, () -> gradeBook.addNewGrade("ABC", "A2", null));
        assertThrows(IllegalArgumentException.class, () -> gradeBook.addNewGrade("  ", "A2", new Score(5, 0, false)));
        assertThrows(IllegalArgumentException.class, () -> gradeBook.addNewGrade("DEF", " ", new Score(5, 0, false)));
        assertThrows(IllegalArgumentException.class, () -> gradeBook.addNewGrade("DEF", "", new Score(100.1, 0, false)));
        assertThrows(IllegalArgumentException.class, () -> gradeBook.addNewGrade("DEF", "", new Score(-0.001, 0, false)));
        //Valid adds
        assertTrue(gradeBook.addNewGrade("DEF", "A1", new Score(95.0, 0, false)));
        assertTrue(gradeBook.addNewGrade("DEF", "A2", new Score(90.0, 0, false)));
        assertTrue(gradeBook.addNewGrade("GHI", "A1", new Score(0, 5, false)));
        //Check if scores match and if it only added it for that person
        List<LearnerRecord> learners4 = gradeBook.getLearners();
        assertEquals(95.0, learners4.getFirst().getGrades().get("a1").getGrade());
        assertEquals(0.0, learners4.getLast().getGrades().get("a1").getGrade());
        //Invalid adds
        assertFalse(gradeBook.addNewGrade("DEF", "A1", new Score(95.0, 0, false)));
        assertFalse(gradeBook.addNewGrade("JLE", "A1", new Score(95.0, 0, false)));
        assertFalse(gradeBook.addNewGrade("GHI", "A4", new Score(95.0, 0, false)));
        assertFalse(gradeBook.addNewGrade("GHJ", "A2", new Score(95.0, 0, false)));
        //Make sure no grades were affected and previous snapshot remains unchanged
        assertEquals(95.0, learners4.getFirst().getGrades().get("a1").getGrade());
        assertEquals(0.0, learners4.getLast().getGrades().get("a1").getGrade());
        List<LearnerRecord> learners5 = gradeBook.getLearners();
        assertEquals(95.0, learners5.getFirst().getGrades().get("a1").getGrade());
        assertEquals(0.0, learners5.getLast().getGrades().get("a1").getGrade());

        //--FIND BY ASSESSMENTS TEST--
        //Invalid id (null/blank)
        assertThrows(NullPointerException.class, ()-> l2.findByAssessment(null));
        assertThrows(IllegalArgumentException.class, ()-> l2.findByAssessment(" "));
        assertThrows(IllegalArgumentException.class, ()-> l2.findByAssessment(""));
        //Non-existent ID
        assertEquals(Optional.empty(), l2.findByAssessment("A4"));
        //Valid ID
        assertEquals(Optional.of(95.0), Optional.of(l2.findByAssessment("A1").get().getGrade()));
        assertEquals(Optional.of(0.0), Optional.of(l3.findByAssessment("A1").get().getGrade()));

        //--FIND BY SCORE RANGE TEST--
        //Invalid range
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(100,95));
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(100,99.999));
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(-0.001,99.999));
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(99.99,-0.001));
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(100.01,0.0));
        assertThrows(IllegalArgumentException.class, ()->l2.findByScoreRange(0.0,100.1));
        //None in range Test
        assertEquals(0, l2.findByScoreRange(0,50).size());
        //In range Test
        assertEquals(2, l2.findByScoreRange(90,95).size());
        assertEquals(1, l2.findByScoreRange(90.1,95).size());
        assertEquals(1, l2.findByScoreRange(90.0,94.99).size());

        //--FIND BY CATEGORY TEST--
        //Invalid Category Search
        assertThrows(NullPointerException.class, ()->l2.findByCategory(null, "Test"));
        assertThrows(NullPointerException.class, ()->l2.findByCategory(gradeBook.getAssessments(), null));
        assertThrows(IllegalArgumentException.class, ()->l2.findByCategory(gradeBook.getAssessments(), " "));
        assertThrows(IllegalArgumentException.class, ()->l2.findByCategory(gradeBook.getAssessments(), "    "));
        assertThrows(IllegalArgumentException.class, ()->l2.findByCategory(gradeBook.getAssessments(), ""));
        //None in Category Test
        assertEquals(0, l2.findByCategory(gradeBook.getAssessments(), "FAKE").size());
        //In Category Test
        assertEquals(2, l2.findByCategory(gradeBook.getAssessments(), "Test").size());
        assertEquals(1, l2.findByCategory(gradeBook.getAssessments(), "Assessment").size());

        //--STANDARD CALCULATION POLICY TEST--
        //Invalid calls
        StandardCalculationPolicy standardCalculationPolicy = new StandardCalculationPolicy();
        assertThrows(NullPointerException.class, ()->standardCalculationPolicy.calculate(null, gradeBook.getAssessments()));
        assertThrows(NullPointerException.class, ()->standardCalculationPolicy.calculate(l2.getGrades(), null));
        //Valid call on empty grades
        assertEquals(0,standardCalculationPolicy.calculate(l1.getGrades(), gradeBook.getAssessments()).getFinalTotal().compareTo(BigDecimal.valueOf(8.33)));
        //Test max score
        assertTrue(l1.addNewGrade(a3, new Score(120, 0, false)));
        assertEquals(0,standardCalculationPolicy.calculate(l1.getGrades(), List.of(a3)).getFinalTotal().compareTo(BigDecimal.valueOf(100.00)));
        assertTrue(l1.addNewGrade(a2, new Score(80, 0, true)));
        assertTrue(l1.addNewGrade(a1, new Score(80, 0, true)));
        assertEquals(0,standardCalculationPolicy.calculate(l1.getGrades(), List.of(a1,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(16.67)));
        //Switch a1 and a2 spots
        assertEquals(0,standardCalculationPolicy.calculate(l1.getGrades(), List.of(a2,a1)).getFinalTotal().compareTo(BigDecimal.valueOf(33.33)));
        //Late penalty
        assertTrue(gradeBook.addNewGrade("GHI", "A3", new Score(90, 1, false)));
        assertTrue(gradeBook.addNewGrade("GHI", "A2", new Score(90, 11, false)));
        //Calculate with late penalty on each individual assessment
        assertEquals(0, standardCalculationPolicy.calculate(l3.getGrades(), List.of(a3)).getFinalTotal().compareTo(BigDecimal.valueOf(73.00)));
        assertEquals(0, standardCalculationPolicy.calculate(l3.getGrades(), List.of(a2)).getFinalTotal().compareTo(BigDecimal.valueOf(70.0)));
        //Test if lowest was dropped
        assertEquals(0, standardCalculationPolicy.calculate(l3.getGrades(), List.of(a3,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(73.00)));
        //Nothing dropped 1 assessment
        assertEquals(Optional.empty(),standardCalculationPolicy.dropLowestAssessment(l3.getGrades(), List.of(a2)));

        Map<String, Score> temp = new HashMap<>();
        assertEquals(Optional.empty(), standardCalculationPolicy.dropLowestAssessment(temp, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"))));
        temp.put("f1", new Score(100, 0, false));
        temp.put("f2", new Score(100, 0, false));
        temp.put("f3", new Score(100, 0, false));
        temp.put("f4", new Score(0, 0, false));
        //All 100
        assertEquals(Optional.empty(),standardCalculationPolicy.dropLowestAssessment(temp, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"))));
        //Zero score gets dropped
        assertEquals(Optional.of("f4"),standardCalculationPolicy.dropLowestAssessment(temp, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"),new Assessment("f4", 20.0, "temp", 100.0, "NotReal"))));

        //Test missing work outside of main calculate method
        assertEquals(50.0, standardCalculationPolicy.missingWork(true));
        assertEquals(0.0, standardCalculationPolicy.missingWork(false));

        //Test rounding outside of main calculate method
        assertEquals(BigDecimal.valueOf(89.34), standardCalculationPolicy.applyRounding(89.3413123));
        assertEquals(0, standardCalculationPolicy.applyRounding(0.0001).compareTo(BigDecimal.valueOf(0.00)));
        assertEquals(0, standardCalculationPolicy.applyRounding(99.999999).compareTo(BigDecimal.valueOf(100.00)));
        assertEquals(0, standardCalculationPolicy.applyRounding(89.345).compareTo(BigDecimal.valueOf(89.35)));
        assertEquals(0, standardCalculationPolicy.applyRounding(65.444).compareTo(BigDecimal.valueOf(65.44)));

        //Test apply late penalty
        assertEquals(78.0, standardCalculationPolicy.applyLatePenalty(new Score(80.0, 1, false), 100.0));
        assertEquals(60.0, standardCalculationPolicy.applyLatePenalty(new Score(80.0, 11, false), 100.0));
        assertEquals(80.0, standardCalculationPolicy.applyLatePenalty(new Score(80.0, 0, false), 100.0));
        assertEquals(62.0, standardCalculationPolicy.applyLatePenalty(new Score(80.0, 9, false), 100.0));
        assertEquals(60.0, standardCalculationPolicy.applyLatePenalty(new Score(80.0, 10, false), 100.0));

        //Test drop lowest outside of main calculate method
        assertEquals(Optional.of("a1"),standardCalculationPolicy.dropLowestAssessment(l3.getGrades(), List.of(a1,a2,a3)));

        LearnerRecord l7 = new LearnerRecord("Ron", "MOP");
        //1 Missing and 1 Late assessments Test
        assertTrue(l7.addNewGrade(a3, new Score(90, 0, true)));
        assertTrue(l7.addNewGrade(a2, new Score(90, 11, false)));
        assertEquals(0, standardCalculationPolicy.calculate(l7.getGrades(), List.of(a3,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(58.00)));

        //--ACCOMMODATED CALCULATION POLICY TEST--
        LearnerRecord l4 = new LearnerRecord("Jerry", "ISP");
        LearnerRecord l5 = new LearnerRecord("Murphy", "PSI");
        LearnerRecord l6 = new LearnerRecord("Baron", "LOL");
        //Invalid calls
        AccommodatedCalculationPolicy accommodatedCalculationPolicy = new AccommodatedCalculationPolicy();
        assertThrows(NullPointerException.class, ()->accommodatedCalculationPolicy.calculate(null, gradeBook.getAssessments()));
        assertThrows(NullPointerException.class, ()->accommodatedCalculationPolicy.calculate(l2.getGrades(), null));
        //Valid call on empty grades
        assertEquals(0,accommodatedCalculationPolicy.calculate(l4.getGrades(), gradeBook.getAssessments()).getFinalTotal().compareTo(BigDecimal.valueOf(31.25)));
        //Add a grade over 100 to check cap
        assertTrue(l4.addNewGrade(a3, new Score(120, 0, false)));
        assertEquals(0,accommodatedCalculationPolicy.calculate(l4.getGrades(), List.of(a3)).getFinalTotal().compareTo(BigDecimal.valueOf(100.00)));
        assertTrue(l4.addNewGrade(a1, new Score(80, 0, true)));
        assertTrue(l4.addNewGrade(a2, new Score(80, 0, true)));
        assertEquals(0,accommodatedCalculationPolicy.calculate(l4.getGrades(), List.of(a1,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(50.0)));
        //Switch a1 and a2 spots
        assertEquals(0,accommodatedCalculationPolicy.calculate(l4.getGrades(), List.of(a2,a1)).getFinalTotal().compareTo(BigDecimal.valueOf(50.0)));
        //Late penalty
        assertTrue(l5.addNewGrade(a3, new Score(90, 1, false)));
        assertTrue(l5.addNewGrade(a2, new Score(90, 21, false)));
        //Calculate with late penalty on each individual assessment
        assertEquals(0, accommodatedCalculationPolicy.calculate(l5.getGrades(), List.of(a3)).getFinalTotal().compareTo(BigDecimal.valueOf(74.00)));
        assertEquals(0, accommodatedCalculationPolicy.calculate(l5.getGrades(), List.of(a2)).getFinalTotal().compareTo(BigDecimal.valueOf(70.00)));
        //Test if lowest was dropped
        assertEquals(0, accommodatedCalculationPolicy.calculate(l5.getGrades(), List.of(a3,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(74.00)));

        //Test missing work outside of main calculate method
        assertEquals(50.0, accommodatedCalculationPolicy.missingWork(true));
        assertEquals(25.0, accommodatedCalculationPolicy.missingWork(false));

        //Test rounding outside of main calculate method
        assertEquals(BigDecimal.valueOf(89.34), accommodatedCalculationPolicy.applyRounding(89.3413123));
        assertEquals(0, accommodatedCalculationPolicy.applyRounding(0.0001).compareTo(BigDecimal.valueOf(0.00)));
        assertEquals(0, accommodatedCalculationPolicy.applyRounding(99.999999).compareTo(BigDecimal.valueOf(100.00)));
        assertEquals(0, accommodatedCalculationPolicy.applyRounding(89.345).compareTo(BigDecimal.valueOf(89.35)));
        assertEquals(0, accommodatedCalculationPolicy.applyRounding(65.444).compareTo(BigDecimal.valueOf(65.44)));

        //Test apply late penalty
        assertEquals(79.0, accommodatedCalculationPolicy.applyLatePenalty(new Score(80.0, 1, false), 100.0));
        assertEquals(60.0, accommodatedCalculationPolicy.applyLatePenalty(new Score(80.0, 21, false), 100.0));
        assertEquals(80.0, accommodatedCalculationPolicy.applyLatePenalty(new Score(80.0, 0, false), 100.0));
        assertEquals(61.0, accommodatedCalculationPolicy.applyLatePenalty(new Score(80.0, 19, false), 100.0));
        assertEquals(60.0, accommodatedCalculationPolicy.applyLatePenalty(new Score(80.0, 20, false), 100.0));

        //Test drop lowest outside of main calculate method
        assertEquals(Optional.of("a1"),accommodatedCalculationPolicy.dropLowestAssessment(l4.getGrades(), List.of(a1,a2,a3)));
        //Nothing dropped 1 assessment
        assertEquals(Optional.empty(),accommodatedCalculationPolicy.dropLowestAssessment(l4.getGrades(), List.of(a2)));

        Map<String, Score> temp2 = new HashMap<>();
        assertEquals(Optional.empty(), accommodatedCalculationPolicy.dropLowestAssessment(temp2, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"))));
        temp2.put("f1", new Score(100, 0, false));
        temp2.put("f2", new Score(100, 0, false));
        temp2.put("f3", new Score(100, 0, false));
        temp2.put("f4", new Score(0, 0, false));
        //All 100
        assertEquals(Optional.empty(),accommodatedCalculationPolicy.dropLowestAssessment(temp2, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"))));
        //Zero score gets dropped
        assertEquals(Optional.of("f4"),accommodatedCalculationPolicy.dropLowestAssessment(temp2, List.of(new Assessment("f1", 20.0, "temp", 100.0, "NotReal"),new Assessment("f2", 20.0, "temp", 100.0, "NotReal"),new Assessment("f3", 20.0, "temp", 100.0, "NotReal"),new Assessment("f4", 20.0, "temp", 100.0, "NotReal"))));

        //1 Missing and 1 Late assessments Test
        assertTrue(l6.addNewGrade(a3, new Score(90, 0, true)));
        assertTrue(l6.addNewGrade(a2, new Score(90, 21, false)));
        assertEquals(0, accommodatedCalculationPolicy.calculate(l6.getGrades(), List.of(a3,a2)).getFinalTotal().compareTo(BigDecimal.valueOf(70.0)));

    }
    @Test
    void resultReportMethodsTest() {

        // Create assessment maps
        Map<String, Score> included = new HashMap<>();
        included.put("A1", new Score(95.0, 0, false));

        Map<String, Score> excluded = new HashMap<>();
        excluded.put("A2", new Score(60.0, 0, false));

        // Create ResultReport
        ResultReport report = new ResultReport(
                new BigDecimal("87.50"),
                included,
                excluded
        );

        //--GET FINAL TOTAL TEST--
        assertEquals(new BigDecimal("87.50"), report.getFinalTotal());

        //--GET INCLUDED ASSESSMENTS TEST--
        assertEquals(included, report.getIncludedAssessments());
        assertThrows(UnsupportedOperationException.class,
                () -> report.getIncludedAssessments().put(
                        "A3", new Score(80.0, 0, false)));

        //--GET EXCLUDED ASSESSMENTS TEST--
        assertEquals(excluded, report.getExcludedAssessments());
        assertThrows(UnsupportedOperationException.class,
                () -> report.getExcludedAssessments().put(
                        "A4", new Score(70.0, 0, false)));

        //--FORMAT REPORT TEST--
        String formattedReport = report.formatReport();

        assertTrue(formattedReport.contains("87.50"));
        assertTrue(formattedReport.contains("A1"));
        assertTrue(formattedReport.contains("A2"));

        //--PRINT REPORT TEST--
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            report.printReport();
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(
                formattedReport + System.lineSeparator(),
                output.toString()
        );
    }
}
