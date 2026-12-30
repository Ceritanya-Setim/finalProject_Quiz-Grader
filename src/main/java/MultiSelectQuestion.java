import java.util.Arrays;

class MultiSelectQuestion extends Question {
    MultiSelectQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    boolean isCorrect(String response) {
        String[] want = answer.split(",");
        String[] got = response.split(",");
        Arrays.sort(want);
        Arrays.sort(got);
        return Arrays.equals(want, got);
    }
}
