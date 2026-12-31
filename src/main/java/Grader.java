// Grader - legacy quiz/exam scoring.  javac Grader.java && java Grader
import java.util.*;

class Submission {
    String student; List<String> responses;
    Submission(String student, List<String> responses){ this.student=student; this.responses=responses; }
}
public class Grader {
    private static final int GRADE_A_MIN = 85;
    private static final int GRADE_B_MIN = 70;
    private static final int GRADE_C_MIN = 60;

    List<Question> questions = new ArrayList<>();
    void add(Question q){ questions.add(q); }
    int score(Submission sub) {
        int total = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            String resp = i < sub.responses.size() ? sub.responses.get(i) : "";
            if (q.isCorrect(resp)) total += q.points;
        }
        return total;
    }
    int maxScore() {
        int max = 0;
        for (Question q : questions) max += q.points;
        return max;
    }
    String report(Submission sub) {
        int s = score(sub); int max = maxScore();
        double pct = max == 0 ? 0 : (s * 100.0 / max);
        return sub.student + ": " + s + "/" + max + " (" + pct + "%) -> " + gradeFor(pct);
    }
    private String gradeFor(double pct) {
        if (pct >= GRADE_A_MIN) return "A";
        if (pct >= GRADE_B_MIN) return "B";
        if (pct >= GRADE_C_MIN) return "C";
        return "F";
    }
    public static void main(String[] a) {
        Grader g = new Grader();
        g.add(Question.of(QuestionType.MC, "2+2?", "4", 10));
        g.add(Question.of(QuestionType.TF, "Java is OO?", "true", 5));
        g.add(Question.of(QuestionType.SHORT, "Capital of France?", "Paris", 15));
        g.add(Question.of(QuestionType.MULTI, "Even numbers?", "2,4,6", 20));
        g.add(Question.of(QuestionType.NUMERIC, "Nilai pi?", "3.14:0.01", 10));
        System.out.println(g.report(new Submission("Ana", Arrays.asList("4", "true", "paris", "6,2,4", "3.14"))));
        System.out.println(g.report(new Submission("Budi", Arrays.asList("3", "true", "London", "2,4", "3"))));
    }
}
