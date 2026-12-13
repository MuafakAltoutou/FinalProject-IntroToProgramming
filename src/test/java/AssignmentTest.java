import org.example.Assignment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AssignmentTest {

    @Test
    @DisplayName("calcAssignmentAvg: 80, 90, 100")
    void testCalcAssignmentAvg_threeScores() {
        Assignment assignment = new Assignment("Quiz", 20);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expResult = 90;
        double result = assignment.calcAssignmentAvg();
        assertEquals(expResult, result, 0.00001);
    }

    @Test
    @DisplayName("calcAssignmentAvg: 80, null, 100")
    void testCalcAssignmentAvg_nullScoreIgnored() {
        Assignment assignment = new Assignment("Quiz", 20);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        double expResult = 90;
        double result = assignment.calcAssignmentAvg();
        assertEquals(expResult, result, 0.00001);
    }

    @Test
    @DisplayName("generateRandomScore: every score is in [0, 100]")
    void testGenerateRandomScore_range() {
        Assignment assignment = new Assignment("Quiz", 20);

        for (int i = 0; i < 200; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            assertTrue(score >= 0 && score <= 100);
        }
    }
}
