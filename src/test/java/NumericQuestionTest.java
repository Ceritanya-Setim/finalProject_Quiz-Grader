import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// Fitur baru: soal angka. Format kunci "nilai" atau "nilai:toleransi".
class NumericQuestionTest {
    private static boolean check(String key, String response) {
        return Question.of(QuestionType.from("numeric"), "?", key, 10).isCorrect(response);
    }

    @Test void exactValueIsCorrectInAnyNotation() {
        assertTrue(check("4", "4.0"));
        assertTrue(check("4", " 4 "));
        assertFalse(check("4", "5"));
    }

    @Test void valueWithinToleranceIsCorrect() {
        assertTrue(check("3.14:0.01", "3.15"));
        assertTrue(check("3.14:0.01", "3.13"));
        assertFalse(check("3.14:0.01", "3.16"));
    }

    @Test void nonNumberIsWrong() {
        assertFalse(check("4", "empat"));
        assertFalse(check("4", ""));
    }
}
