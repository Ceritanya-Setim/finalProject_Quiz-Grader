import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

// Characterization test: mendokumentasikan perilaku kode lama sebelum refactoring, termasuk yang terlihat aneh.
class GraderTest {
    private static Question q(String type, String answer, int points) {
        return new Question(type, "?", answer, points);
    }

    private static int score(Question question, String... responses) {
        Grader g = new Grader();
        g.add(question);
        return g.score(new Submission("x", Arrays.asList(responses)));
    }

    private static String report(int correct, int wrong) {
        Grader g = new Grader();
        g.add(q("mc", "a", correct));
        g.add(q("mc", "b", wrong));
        return g.report(new Submission("x", Arrays.asList("a", "salah")));
    }

    @Test void multipleChoiceIgnoresCaseButNotSpaces() {
        assertEquals(10, score(q("mc", "a", 10), "A"));
        assertEquals(0, score(q("mc", "a", 10), " a "));
    }

    @Test void trueFalseIgnoresCase() {
        assertEquals(5, score(q("tf", "true", 5), "TRUE"));
        assertEquals(0, score(q("tf", "true", 5), "false"));
    }

    @Test void shortAnswerTrimsAndIgnoresCase() {
        assertEquals(15, score(q("short", " Paris ", 15), "  paris"));
    }

    @Test void multiSelectIgnoresOrderButNotSpacesOrCase() {
        assertEquals(20, score(q("multi", "2,4,6", 20), "6,2,4"));
        assertEquals(0, score(q("multi", "2,4,6", 20), "2, 4, 6"));
        assertEquals(0, score(q("multi", "a,b", 20), "A,B"));
        assertEquals(0, score(q("multi", "2,4,6", 20), "2,4"));
    }

    @Test void unknownTypeScoresZeroButCountsInMax() {
        Grader g = new Grader();
        g.add(q("essay", "x", 10));
        assertEquals(0, g.score(new Submission("x", Arrays.asList("x"))));
        assertEquals(10, g.maxScore());
    }

    @Test void missingResponseScoresZero() {
        assertEquals(0, score(q("mc", "a", 10)));
    }

    @Test void gradeBandBoundaries() {
        assertEquals("x: 85/100 (85.0%) -> A", report(85, 15));
        assertEquals("x: 84/100 (84.0%) -> B", report(84, 16));
        assertEquals("x: 70/100 (70.0%) -> B", report(70, 30));
        assertEquals("x: 69/100 (69.0%) -> C", report(69, 31));
        assertEquals("x: 60/100 (60.0%) -> C", report(60, 40));
        assertEquals("x: 59/100 (59.0%) -> F", report(59, 41));
    }

    @Test void emptyQuizIsZeroPercent() {
        assertEquals("x: 0/0 (0.0%) -> F", new Grader().report(new Submission("x", Arrays.asList())));
    }
}
