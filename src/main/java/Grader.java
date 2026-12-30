// Grader - legacy quiz/exam scoring.  javac Grader.java && java Grader
import java.util.*;

class Question {
    String type; String prompt; String answer; int points;
    Question(String type, String prompt, String answer, int points){ this.type=type; this.prompt=prompt; this.answer=answer; this.points=points; }
    static Question of(String type, String prompt, String answer, int points){ return new Question(type, prompt, answer, points); }
}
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
            if (isCorrect(q, resp)) total += q.points;
        }
        return total;
    }
    private boolean isCorrect(Question q, String resp) {
        if (q.type.equals("mc")) return resp.equalsIgnoreCase(q.answer);
        if (q.type.equals("tf")) return resp.equalsIgnoreCase(q.answer);
        if (q.type.equals("short")) return resp.trim().equalsIgnoreCase(q.answer.trim());
        if (q.type.equals("multi")) {
            String[] want = q.answer.split(","); String[] got = resp.split(",");
            Arrays.sort(want); Arrays.sort(got);
            return Arrays.equals(want, got);
        }
        return false;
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
        g.add(Question.of("mc", "2+2?", "4", 10));
        g.add(Question.of("tf", "Java is OO?", "true", 5));
        g.add(Question.of("short", "Capital of France?", "Paris", 15));
        g.add(Question.of("multi", "Even numbers?", "2,4,6", 20));
        System.out.println(g.report(new Submission("Ana", Arrays.asList("4", "true", "paris", "6,2,4"))));
        System.out.println(g.report(new Submission("Budi", Arrays.asList("3", "true", "London", "2,4"))));
    }
}
