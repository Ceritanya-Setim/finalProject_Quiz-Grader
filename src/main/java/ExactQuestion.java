class ExactQuestion extends Question {
    ExactQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    boolean isCorrect(String response) {
        return response.equalsIgnoreCase(answer);
    }
}
