import java.math.BigDecimal;

class NumericQuestion extends Question {
    NumericQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    boolean isCorrect(String response) {
        String[] key = answer.split(":");
        BigDecimal expected = new BigDecimal(key[0].trim());
        BigDecimal tolerance = key.length > 1 ? new BigDecimal(key[1].trim()) : BigDecimal.ZERO;
        try {
            BigDecimal actual = new BigDecimal(response.trim());
            return actual.subtract(expected).abs().compareTo(tolerance) <= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
