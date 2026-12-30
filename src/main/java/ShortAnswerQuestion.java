class ShortAnswerQuestion extends Question {
    ShortAnswerQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    boolean isCorrect(String response) {
        return response.trim().equalsIgnoreCase(answer.trim());
    }
}
