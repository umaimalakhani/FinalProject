import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AssignmentTest {

    @Test
    void testCalcAssignmentAvg_validScores() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(70);

        double result = assignment.calcAssignmentAvg();
        double expected = 80.0;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_nullScore() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(90);

        double result = assignment.calcAssignmentAvg();
        double expected = 85.0;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_emptyScores() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        double result = assignment.calcAssignmentAvg();
        double expected = 0.0;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_singleScore() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        assignment.getScores().add(75);

        double result = assignment.calcAssignmentAvg();
        double expected = 75.0;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_validRange() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        for (int i = 0; i < 100; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void testGenerateRandomScore_sameSize() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        int result = assignment.getScores().size();
        int expected = 3;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_emptyScores() {
        Assignment assignment = new Assignment("Assignment 1", 20);

        assignment.generateRandomScore();

        Assertions.assertTrue(assignment.getScores().isEmpty());
    }
}